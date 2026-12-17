package com.jzo2o.market.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.common.expcetions.BadRequestException;
import com.jzo2o.common.expcetions.CommonException;
import com.jzo2o.common.model.CurrentUserInfo;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.common.utils.*;
import com.jzo2o.market.enums.CouponStatusEnum;
import com.jzo2o.market.mapper.CouponMapper;
import com.jzo2o.market.model.domain.Activity;
import com.jzo2o.market.model.domain.Coupon;
import com.jzo2o.market.model.dto.request.CouponOperationPageQueryReqDTO;
import com.jzo2o.market.model.dto.request.SeizeCouponReqDTO;
import com.jzo2o.market.model.dto.response.CouponInfoResDTO;
import com.jzo2o.market.service.IActivityService;
import com.jzo2o.market.service.ICouponService;
import com.jzo2o.market.service.ICouponUseBackService;
import com.jzo2o.market.service.ICouponWriteOffService;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.mysql.utils.PageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static com.jzo2o.market.constants.RedisConstants.RedisKey.COUPON_RESOURCE_STOCK;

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
public class CouponServiceImpl extends ServiceImpl<CouponMapper, Coupon> implements ICouponService {

    /**
     * 我的优惠券列表每页条数
     */
    private static final int QUERY_LIST_LIMIT = 10;

    @Resource(name = "seizeCouponScript")
    private DefaultRedisScript<String> seizeCouponScript;

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private IActivityService activityService;

    @Resource
    private ICouponUseBackService couponUseBackService;

    @Resource
    private ICouponWriteOffService couponWriteOffService;

    @Override
    public PageResult<CouponInfoResDTO> queryForPageOfOperation(CouponOperationPageQueryReqDTO reqDTO) {
        if (ObjectUtils.isNull(reqDTO.getActivityId())) {
            throw new BadRequestException("请先选择活动");
        }
        // 1.构建分页及查询条件
        Page<Coupon> page = PageUtils.parsePageQuery(reqDTO, Coupon.class);
        QueryWrapper<Coupon> queryWrapper = Wrappers.<Coupon>query()
                .eq("activity_id", reqDTO.getActivityId());
        // 未指定排序字段时默认按创建时间倒序
        if (StringUtils.isEmpty(reqDTO.getOrderBy1())) {
            queryWrapper.orderByDesc("create_time");
        }
        // 2.分页查询
        Page<Coupon> couponPage = baseMapper.selectPage(page, queryWrapper);
        return PageUtils.toPage(couponPage, CouponInfoResDTO.class);
    }

    @Override
    public List<CouponInfoResDTO> queryForList(Long lastId, Long userId, Integer status) {
        List<Coupon> coupons = lambdaQuery()
                .eq(Coupon::getUserId, userId)
                .eq(Coupon::getStatus, status)
                .lt(ObjectUtils.isNotNull(lastId), Coupon::getId, lastId)
                .orderByDesc(Coupon::getId)
                .last("limit " + QUERY_LIST_LIMIT)
                .list();
        if (CollUtils.isEmpty(coupons)) {
            return CollUtils.emptyList();
        }
        return BeanUtils.copyToList(coupons, CouponInfoResDTO.class);
    }

    @Override
    public void processExpireCoupon() {
        lambdaUpdate()
                .eq(Coupon::getStatus, CouponStatusEnum.NO_USE.getStatus())
                .le(Coupon::getValidityTime, LocalDateTime.now())
                .set(Coupon::getStatus, CouponStatusEnum.INVALID.getStatus())
                .update();
    }

    @Override
    public void seizeCoupon(SeizeCouponReqDTO reqDTO) {
        // 1.校验活动是否可抢
        Activity activity = activityService.queryActivityFromCacheById(reqDTO.getId());
        LocalDateTime now = DateUtils.now();
        if (ObjectUtils.isNull(activity) || activity.getDistributeStartTime().isAfter(now)) {
            throw new CommonException("活动未开始");
        }
        if (activity.getDistributeEndTime().isBefore(now)) {
            throw new CommonException("活动已结束");
        }
        // 2.校验是否重复领取
        Long userId = UserContext.currentUserId();
        long existCount = count(Wrappers.<Coupon>lambdaQuery()
                .eq(Coupon::getUserId, userId)
                .eq(Coupon::getActivityId, activity.getId()));
        if (existCount > 0) {
            throw new CommonException("您已领取过该优惠券");
        }
        // 3.扣减库存，无限量活动不扣减
        boolean unlimited = ObjectUtils.isNull(activity.getTotalNum()) || activity.getTotalNum() <= 0;
        String stockKey = String.format(COUPON_RESOURCE_STOCK, activity.getId() % 10);
        String stockField = String.valueOf(activity.getId());
        if (!unlimited) {
            // Redis 自减，小于0表示没有库存
            Long afterSub = redisTemplate.opsForHash().increment(stockKey, stockField, -1);
            log.info("活动{}扣减库存后剩余：{}", activity.getName(), afterSub);
            if (afterSub < 0) {
                redisTemplate.opsForHash().increment(stockKey, stockField, 1);
                throw new CommonException("抢光了");
            }
            // 数据库乐观锁保底，防止超卖
            int flag = activityService.updateActivityStock(activity.getId(), 1);
            if (flag == 0) {
                redisTemplate.opsForHash().increment(stockKey, stockField, 1);
                throw new CommonException("抢光了");
            }
        }
        // 4.生成优惠券
        addToCoupon(activity, userId);
    }

    /**
     * 插入优惠券记录
     *
     * @param activity 活动信息
     * @param userId   用户id
     */
    private void addToCoupon(Activity activity, Long userId) {
        Coupon coupon = BeanUtils.copyBean(activity, Coupon.class);
        coupon.setId(IdUtils.getSnowflakeNextId());
        // 创建时间、更新时间交由数据库默认值填充，不能沿用活动的创建时间
        coupon.setCreateTime(null);
        coupon.setUpdateTime(null);
        coupon.setActivityId(activity.getId());
        coupon.setUserId(userId);
        CurrentUserInfo currentUserInfo = UserContext.currentUser();
        if (ObjectUtils.isNotNull(currentUserInfo)) {
            coupon.setUserName(currentUserInfo.getName());
        }
        coupon.setStatus(CouponStatusEnum.NO_USE.getStatus());
        coupon.setValidityTime(activity.getDistributeEndTime());
        save(coupon);
    }

}
