package com.jzo2o.customer.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import com.jzo2o.api.publics.MapApi;
import com.jzo2o.api.publics.dto.response.LocationResDTO;
import com.jzo2o.common.expcetions.BadRequestException;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.common.utils.BeanUtils;
import com.jzo2o.common.utils.CollUtils;
import com.jzo2o.common.utils.NumberUtils;
import com.jzo2o.common.utils.StringUtils;
import com.jzo2o.customer.mapper.AddressBookMapper;
import com.jzo2o.customer.model.domain.AddressBook;
import com.jzo2o.customer.model.dto.request.AddressBookPageQueryReqDTO;
import com.jzo2o.customer.model.dto.request.AddressBookUpsertReqDTO;
import com.jzo2o.customer.service.IAddressBookService;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.mysql.utils.PageUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 地址薄 服务实现类
 * </p>
 *
 * @author itcast
 * @since 2023-07-06
 */
@Service
public class AddressBookServiceImpl extends ServiceImpl<AddressBookMapper, AddressBook> implements IAddressBookService {

    @Resource
    private MapApi mapApi;

    @Override
    public List<AddressBookResDTO> getByUserIdAndCity(Long userId, String city) {

        List<AddressBook> addressBooks = lambdaQuery()
                .eq(AddressBook::getUserId, userId)
                .eq(AddressBook::getCity, city)
                .list();
        if(CollUtils.isEmpty(addressBooks)) {
            return new ArrayList<>();
        }
        return BeanUtils.copyToList(addressBooks, AddressBookResDTO.class);
    }

    /**
     * 新增地址簿
     *
     * @param addressBookUpsertReqDTO 地址簿新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(AddressBookUpsertReqDTO addressBookUpsertReqDTO) {
        Long userId = UserContext.currentUserId();
        AddressBook addressBook = BeanUtil.toBean(addressBookUpsertReqDTO, AddressBook.class);
        addressBook.setUserId(userId);
        // 设置为默认地址时，先取消该用户其他地址的默认标记
        if (ObjectUtil.equal(addressBook.getIsDefault(), 1)) {
            clearDefault(userId);
        }
        // 处理经纬度
        fillLocation(addressBook, addressBookUpsertReqDTO);
        baseMapper.insert(addressBook);
    }

    /**
     * 地址簿分页查询
     *
     * @param addressBookPageQueryReqDTO 分页查询条件
     * @return 分页结果
     */
    @Override
    public PageResult<AddressBookResDTO> page(AddressBookPageQueryReqDTO addressBookPageQueryReqDTO) {
        Page<AddressBook> page = PageUtils.parsePageQuery(addressBookPageQueryReqDTO, AddressBook.class);
        Page<AddressBook> addressBookPage = lambdaQuery()
                .eq(AddressBook::getUserId, UserContext.currentUserId())
                .page(page);
        return PageUtils.toPage(addressBookPage, AddressBookResDTO.class);
    }

    /**
     * 查询地址簿详情
     *
     * @param id 地址簿id
     * @return 地址簿详情
     */
    @Override
    public AddressBookResDTO findById(Long id) {
        AddressBook addressBook = lambdaQuery()
                .eq(AddressBook::getId, id)
                .eq(AddressBook::getUserId, UserContext.currentUserId())
                .one();
        return BeanUtils.copyBean(addressBook, AddressBookResDTO.class);
    }

    /**
     * 修改地址簿
     *
     * @param id                      地址簿id
     * @param addressBookUpsertReqDTO 地址簿修改信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Long id, AddressBookUpsertReqDTO addressBookUpsertReqDTO) {
        Long userId = UserContext.currentUserId();
        // 校验地址是否存在且属于当前用户
        AddressBook existAddressBook = lambdaQuery()
                .eq(AddressBook::getId, id)
                .eq(AddressBook::getUserId, userId)
                .one();
        if (existAddressBook == null) {
            throw new BadRequestException("地址不存在");
        }
        AddressBook addressBook = BeanUtil.toBean(addressBookUpsertReqDTO, AddressBook.class);
        addressBook.setId(id);
        // 设置为默认地址时，先取消该用户其他地址的默认标记
        if (ObjectUtil.equal(addressBook.getIsDefault(), 1)) {
            clearDefault(userId);
        }
        // 处理经纬度
        fillLocation(addressBook, addressBookUpsertReqDTO);
        baseMapper.updateById(addressBook);
    }

    /**
     * 批量删除地址簿
     *
     * @param ids 地址簿id列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDelete(List<Long> ids) {
        if (CollUtils.isEmpty(ids)) {
            return;
        }
        remove(Wrappers.<AddressBook>lambdaQuery()
                .eq(AddressBook::getUserId, UserContext.currentUserId())
                .in(AddressBook::getId, ids));
    }

    /**
     * 设置/取消默认地址
     *
     * @param flag 是否为默认地址，0：否，1：是
     * @param id   地址簿id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setDefault(Integer flag, Long id) {
        Long userId = UserContext.currentUserId();
        AddressBook addressBook = lambdaQuery()
                .eq(AddressBook::getId, id)
                .eq(AddressBook::getUserId, userId)
                .one();
        if (addressBook == null) {
            throw new BadRequestException("地址不存在");
        }
        // 设置为默认地址时，先取消该用户其他地址的默认标记
        if (ObjectUtil.equal(flag, 1)) {
            clearDefault(userId);
        }
        lambdaUpdate()
                .eq(AddressBook::getId, id)
                .eq(AddressBook::getUserId, userId)
                .set(AddressBook::getIsDefault, flag)
                .update();
    }

    /**
     * 获取当前用户的默认地址
     *
     * @return 默认地址
     */
    @Override
    public AddressBookResDTO getDefaultAddress() {
        AddressBook addressBook = lambdaQuery()
                .eq(AddressBook::getUserId, UserContext.currentUserId())
                .eq(AddressBook::getIsDefault, 1)
                .one();
        return BeanUtils.copyBean(addressBook, AddressBookResDTO.class);
    }

    /**
     * 取消用户所有地址的默认标记
     *
     * @param userId 用户id
     */
    private void clearDefault(Long userId) {
        lambdaUpdate()
                .eq(AddressBook::getUserId, userId)
                .eq(AddressBook::getIsDefault, 1)
                .set(AddressBook::getIsDefault, 0)
                .update();
    }

    /**
     * 填充经纬度：优先使用请求中的经纬度，否则调用地图服务根据详细地址解析
     *
     * @param addressBook             地址簿实体
     * @param addressBookUpsertReqDTO 地址簿新增更新信息
     */
    private void fillLocation(AddressBook addressBook, AddressBookUpsertReqDTO addressBookUpsertReqDTO) {
        String location = addressBookUpsertReqDTO.getLocation();
        if (StringUtils.isEmpty(location)) {
            LocationResDTO locationResDTO = mapApi.getLocationByAddress(
                    addressBookUpsertReqDTO.getProvince() + addressBookUpsertReqDTO.getCity()
                            + addressBookUpsertReqDTO.getCounty() + addressBookUpsertReqDTO.getAddress());
            if (locationResDTO == null || StringUtils.isEmpty(locationResDTO.getLocation())) {
                return;
            }
            location = locationResDTO.getLocation();
        }
        // 经纬度格式：经度,纬度
        String[] lonAndLat = location.split(",");
        if (lonAndLat.length == 2) {
            addressBook.setLon(NumberUtils.parseDouble(lonAndLat[0]));
            addressBook.setLat(NumberUtils.parseDouble(lonAndLat[1]));
        }
    }
}
