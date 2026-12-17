package com.jzo2o.customer.service;

import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.customer.model.domain.AddressBook;
import com.jzo2o.customer.model.dto.request.AddressBookPageQueryReqDTO;
import com.jzo2o.customer.model.dto.request.AddressBookUpsertReqDTO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 地址薄 服务类
 * </p>
 *
 * @author itcast
 * @since 2023-07-06
 */
public interface IAddressBookService extends IService<AddressBook> {

    /**
     * 根据用户id和城市编码获取地址
     *
     * @param userId 用户id
     * @param cityCode 城市编码
     * @return 地址编码
     */
    List<AddressBookResDTO> getByUserIdAndCity(Long userId, String cityCode);

    /**
     * 新增地址簿
     *
     * @param addressBookUpsertReqDTO 地址簿新增信息
     */
    void save(AddressBookUpsertReqDTO addressBookUpsertReqDTO);

    /**
     * 地址簿分页查询
     *
     * @param addressBookPageQueryReqDTO 分页查询条件
     * @return 分页结果
     */
    PageResult<AddressBookResDTO> page(AddressBookPageQueryReqDTO addressBookPageQueryReqDTO);

    /**
     * 查询地址簿详情
     *
     * @param id 地址簿id
     * @return 地址簿详情
     */
    AddressBookResDTO findById(Long id);

    /**
     * 修改地址簿
     *
     * @param id                      地址簿id
     * @param addressBookUpsertReqDTO 地址簿修改信息
     */
    void update(Long id, AddressBookUpsertReqDTO addressBookUpsertReqDTO);

    /**
     * 批量删除地址簿
     *
     * @param ids 地址簿id列表
     */
    void batchDelete(List<Long> ids);

    /**
     * 设置/取消默认地址
     *
     * @param flag 是否为默认地址，0：否，1：是
     * @param id   地址簿id
     */
    void setDefault(Integer flag, Long id);

    /**
     * 获取当前用户的默认地址
     *
     * @return 默认地址
     */
    AddressBookResDTO getDefaultAddress();
}
