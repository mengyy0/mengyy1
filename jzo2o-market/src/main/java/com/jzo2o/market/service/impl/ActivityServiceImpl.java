package com.jzo2o.market.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.common.expcetions.BadRequestException;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.common.utils.*;
import com.jzo2o.market.constants.TabTypeConstants;
import com.jzo2o.market.enums.ActivityStatusEnum;
import com.jzo2o.market.enums.CouponStatusEnum;
import com.jzo2o.market.mapper.ActivityMapper;
import com.jzo2o.market.model.domain.Activity;
import com.jzo2o.market.model.domain.Coupon;
import com.jzo2o.market.model.domain.CouponWriteOff;
import com.jzo2o.market.model.dto.request.ActivityQueryForPageReqDTO;
import com.jzo2o.market.model.dto.request.ActivitySaveReqDTO;
import com.jzo2o.market.model.dto.response.ActivityInfoResDTO;
import com.jzo2o.market.model.dto.response.SeizeCouponInfoResDTO;
import com.jzo2o.market.service.IActivityService;
import com.jzo2o.market.service.ICouponService;
import com.jzo2o.market.service.ICouponWriteOffService;
import com.jzo2o.mysql.utils.PageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.jzo2o.market.constants.RedisConstants.RedisKey.ACTIVITY_CACHE_LIST;
import static com.jzo2o.market.constants.RedisConstants.RedisKey.COUPON_RESOURCE_STOCK;
import static com.jzo2o.market.enums.ActivityStatusEnum.*;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author itcast
 * @since 2023-09-16
 */
@Service
@Slf4j
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements IActivityService {

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private ICouponService couponService;

    @Resource
    private ICouponWriteOffService couponWriteOffService;

    @Override
    public PageResult<ActivityInfoResDTO> queryForPage(ActivityQueryForPageReqDTO reqDTO) {
        // 1.构建分页及查询条件
        Page<Activity> page = PageUtils.parsePageQuery(reqDTO, Activity.class);
        QueryWrapper<Activity> queryWrapper = Wrappers.<Activity>query()
                .eq(ObjectUtils.isNotNull(reqDTO.getId()), "id", reqDTO.getId())
                .like(StringUtils.isNotEmpty(reqDTO.getName()), "name", reqDTO.getName())
                .eq(ObjectUtils.isNotNull(reqDTO.getType()), "type", reqDTO.getType())
                .eq(ObjectUtils.isNotNull(reqDTO.getStatus()), "status", reqDTO.getStatus());
        // 未指定排序字段时默认按创建时间倒序
        if (StringUtils.isEmpty(reqDTO.getOrderBy1())) {
            queryWrapper.orderByDesc("create_time");
        }
        // 2.分页查询
        Page<Activity> activityPage = baseMapper.selectPage(page, queryWrapper);
        PageResult<ActivityInfoResDTO> result = PageUtils.toPage(activityPage, ActivityInfoResDTO.class);
        // 3.填充领取数量、核销数量
        fillStatistics(result.getList());
        return result;
    }

    @Override
    public ActivityInfoResDTO queryById(Long id) {
        Activity activity = baseMapper.selectById(id);
        if (ObjectUtils.isNull(activity)) {
            throw new BadRequestException("活动不存在");
        }
        ActivityInfoResDTO resDTO = BeanUtils.copyBean(activity, ActivityInfoResDTO.class);
        fillStatistics(resDTO);
        return resDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(ActivitySaveReqDTO reqDTO) {
        // 1.校验活动信息
        reqDTO.check();
        Activity activity = BeanUtils.copyBean(reqDTO, Activity.class);
        // 2.按发放时间计算活动状态
        LocalDateTime now = DateUtils.now();
        activity.setStatus(activity.getDistributeStartTime().isAfter(now)
                ? NO_DISTRIBUTE.getStatus() : DISTRIBUTING.getStatus());

        // 3.新增
        if (ObjectUtils.isNull(activity.getId())) {
            activity.setId(IdUtils.getSnowflakeNextId());
            activity.setStockNum(activity.getTotalNum());
            baseMapper.insert(activity);
            return;
        }

        // 4.修改
        Activity exist = baseMapper.selectById(activity.getId());
        if (ObjectUtils.isNull(exist)) {
            throw new BadRequestException("活动不存在");
        }
        if (ActivityStatusEnum.LOSE_EFFICACY.equals(exist.getStatus())
                || ActivityStatusEnum.VOIDED.equals(exist.getStatus())) {
            throw new BadRequestException("活动已失效或已作废，不允许修改");
        }
        activity.setStockNum(calculateStockNum(activity));
        baseMapper.updateById(activity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void revoke(Long id) {
        Activity activity = baseMapper.selectById(id);
        if (ObjectUtils.isNull(activity)) {
            throw new BadRequestException("活动不存在");
        }
        if (!NO_DISTRIBUTE.equals(activity.getStatus()) && !DISTRIBUTING.equals(activity.getStatus())) {
            throw new BadRequestException("当前活动状态不允许撤销");
        }
        // 1.活动状态改为作废
        lambdaUpdate()
                .eq(Activity::getId, id)
                .set(Activity::getStatus, VOIDED.getStatus())
                .update();
        // 2.该活动下所有未使用的优惠券改为已失效
        couponService.update(Wrappers.<Coupon>lambdaUpdate()
                .eq(Coupon::getActivityId, id)
                .eq(Coupon::getStatus, CouponStatusEnum.NO_USE.getStatus())
                .set(Coupon::getStatus, CouponStatusEnum.INVALID.getStatus()));
    }

    @Override
    public void updateStatus() {
        LocalDateTime now = DateUtils.now();
        // 1.待生效活动到达开始时间改为进行中
        lambdaUpdate()
                .set(Activity::getStatus, DISTRIBUTING.getStatus())
                .eq(Activity::getStatus, NO_DISTRIBUTE.getStatus())
                .le(Activity::getDistributeStartTime, now)
                .gt(Activity::getDistributeEndTime, now)
                .update();
        // 2.待生效、进行中的活动到达发放结束时间改为已失效
        lambdaUpdate()
                .set(Activity::getStatus, LOSE_EFFICACY.getStatus())
                .in(Activity::getStatus, NO_DISTRIBUTE.getStatus(), DISTRIBUTING.getStatus())
                .lt(Activity::getDistributeEndTime, now)
                .update();
    }

    @Override
    public List<SeizeCouponInfoResDTO> queryForListFromCache(Integer tabType) {
        Object activityList = redisTemplate.opsForValue().get(ACTIVITY_CACHE_LIST);
        if (ObjectUtils.isNull(activityList)) {
            return CollUtils.emptyList();
        }
        List<Activity> couponList = JsonUtils.toList(activityList.toString(), Activity.class);
        if (CollUtils.isEmpty(couponList)) {
            return CollUtils.emptyList();
        }
        // 根据当前时间重新计算活动状态，解决缓存状态延迟问题
        couponList.forEach(activity -> activity.setStatus(getStatus(activity.getDistributeStartTime(),
                activity.getDistributeEndTime(), activity.getStatus())));
        // 根据tabType确定要查询的状态
        int queryStatus = TabTypeConstants.NO_START == tabType
                ? NO_DISTRIBUTE.getStatus() : DISTRIBUTING.getStatus();
        // 过滤数据
        List<Activity> filterList = couponList.stream()
                .filter(activity -> activity.getStatus() == queryStatus)
                .collect(Collectors.toList());
        // 转换返回模型，剩余库存取缓存中的库存数量
        List<SeizeCouponInfoResDTO> resDTOList = BeanUtils.copyToList(filterList, SeizeCouponInfoResDTO.class);
        resDTOList.forEach(resDTO -> resDTO.setRemainNum(resDTO.getStockNum()));
        return resDTOList;
    }

    @Override
    public Activity queryActivityFromCacheById(Long id) {
        Object activityList = redisTemplate.opsForValue().get(ACTIVITY_CACHE_LIST);
        if (ObjectUtils.isNull(activityList)) {
            return null;
        }
        List<Activity> list = JsonUtils.toList(activityList.toString(), Activity.class);
        if (CollUtils.isEmpty(list)) {
            return null;
        }
        return list.stream().filter(activity -> activity.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public int updateActivityStock(Long id, Integer num) {
        return baseMapper.updateStockNum(id, num);
    }

    @Override
    public void preHeat() {
        LocalDateTime now = DateUtils.now();
        // 1.查询进行中未结束的活动 + 1个月内待开始的活动
        LambdaQueryWrapper<Activity> wrapper = Wrappers.<Activity>lambdaQuery()
                .in(Activity::getStatus, NO_DISTRIBUTE.getStatus(), DISTRIBUTING.getStatus())
                .le(Activity::getDistributeStartTime, now.plusDays(30))
                .gt(Activity::getDistributeEndTime, now)
                .orderByAsc(Activity::getDistributeStartTime);
        List<Activity> list = baseMapper.selectList(wrapper);
        if (CollUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        // 2.活动列表写入缓存
        redisTemplate.opsForValue().set(ACTIVITY_CACHE_LIST, JsonUtils.toJsonStr(list));
        // 3.预热库存
        for (Activity activity : list) {
            // 无限量活动无需预热库存
            if (ObjectUtils.isNull(activity.getTotalNum()) || activity.getTotalNum() <= 0) {
                continue;
            }
            String stockKey = String.format(COUPON_RESOURCE_STOCK, activity.getId() % 10);
            String stockField = String.valueOf(activity.getId());
            // 仅在库存不存在时初始化，避免覆盖已扣减的实时库存
            redisTemplate.opsForHash().putIfAbsent(stockKey, stockField, activity.getStockNum());
            // 过期时间设置为活动结束时间+1天
            long minutes = Duration.between(now, activity.getDistributeEndTime().plusDays(1)).toMinutes();
            if (minutes > 0) {
                redisTemplate.expire(stockKey, minutes, TimeUnit.MINUTES);
            }
        }
    }

    /**
     * 按当前时间计算活动状态
     *
     * @param distributeStartTime 发放开始时间
     * @param distributeEndTime   发放结束时间
     * @param status              原状态
     * @return 实时活动状态
     */
    private int getStatus(LocalDateTime distributeStartTime, LocalDateTime distributeEndTime, Integer status) {
        LocalDateTime now = DateUtils.now();
        if (distributeStartTime.isBefore(now) && distributeEndTime.isAfter(now)) {
            return DISTRIBUTING.getStatus();
        }
        if (distributeStartTime.isAfter(now)) {
            return NO_DISTRIBUTE.getStatus();
        }
        if (distributeEndTime.isBefore(now)) {
            return LOSE_EFFICACY.getStatus();
        }
        return ObjectUtils.isNull(status) ? NO_DISTRIBUTE.getStatus() : status;
    }

    /**
     * 计算剩余库存，无限量时为0
     *
     * @param activity 活动信息
     * @return 剩余库存
     */
    private Integer calculateStockNum(Activity activity) {
        if (ObjectUtils.isNull(activity.getTotalNum()) || activity.getTotalNum() <= 0) {
            return 0;
        }
        long receiveNum = couponService.count(Wrappers.<Coupon>lambdaQuery()
                .eq(Coupon::getActivityId, activity.getId()));
        return (int) Math.max(activity.getTotalNum() - receiveNum, 0);
    }

    /**
     * 批量填充活动列表的领取数量、核销数量
     *
     * @param list 活动列表
     */
    private void fillStatistics(List<ActivityInfoResDTO> list) {
        if (CollUtils.isEmpty(list)) {
            return;
        }
        List<Long> activityIds = list.stream().map(ActivityInfoResDTO::getId).collect(Collectors.toList());
        Map<Long, Integer> receiveMap = countGroupByActivityId(couponService.listMaps(
                new QueryWrapper<Coupon>().select("activity_id", "count(*) as num")
                        .in("activity_id", activityIds).groupBy("activity_id")));
        Map<Long, Integer> writeOffMap = countGroupByActivityId(couponWriteOffService.listMaps(
                new QueryWrapper<CouponWriteOff>().select("activity_id", "count(*) as num")
                        .in("activity_id", activityIds).groupBy("activity_id")));
        list.forEach(dto -> {
            dto.setReceiveNum(receiveMap.getOrDefault(dto.getId(), 0));
            dto.setWriteOffNum(writeOffMap.getOrDefault(dto.getId(), 0));
        });
    }

    /**
     * 填充单个活动的领取数量、核销数量
     *
     * @param resDTO 活动信息
     */
    private void fillStatistics(ActivityInfoResDTO resDTO) {
        resDTO.setReceiveNum((int) couponService.count(Wrappers.<Coupon>lambdaQuery()
                .eq(Coupon::getActivityId, resDTO.getId())));
        resDTO.setWriteOffNum((int) couponWriteOffService.count(Wrappers.<CouponWriteOff>lambdaQuery()
                .eq(CouponWriteOff::getActivityId, resDTO.getId())));
    }

    /**
     * 将 activity_id 分组统计结果转换为 map
     *
     * @param rows 统计结果
     * @return 活动id与数量的映射
     */
    private Map<Long, Integer> countGroupByActivityId(List<Map<String, Object>> rows) {
        Map<Long, Integer> result = new HashMap<>();
        if (CollUtils.isEmpty(rows)) {
            return result;
        }
        for (Map<String, Object> row : rows) {
            Object activityId = row.get("activity_id");
            Object num = row.get("num");
            if (ObjectUtils.isNull(activityId) || ObjectUtils.isNull(num)) {
                continue;
            }
            result.put(((Number) activityId).longValue(), ((Number) num).intValue());
        }
        return result;
    }

}
