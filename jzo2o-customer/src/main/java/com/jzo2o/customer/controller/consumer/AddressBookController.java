package com.jzo2o.customer.controller.consumer;

import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.customer.model.dto.request.AddressBookPageQueryReqDTO;
import com.jzo2o.customer.model.dto.request.AddressBookUpsertReqDTO;
import com.jzo2o.customer.service.IAddressBookService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用户端 - 地址簿相关接口
 *
 * @author itcast
 */
@RestController("consumerAddressBookController")
@RequestMapping("/consumer/address-book")
@Api(tags = "用户端 - 地址簿相关接口")
public class AddressBookController {

    @Resource
    private IAddressBookService addressBookService;

    @PostMapping
    @ApiOperation("新增地址簿")
    public void save(@RequestBody @Validated AddressBookUpsertReqDTO addressBookUpsertReqDTO) {
        addressBookService.save(addressBookUpsertReqDTO);
    }

    @GetMapping("/page")
    @ApiOperation("地址簿分页查询")
    public PageResult<AddressBookResDTO> page(AddressBookPageQueryReqDTO addressBookPageQueryReqDTO) {
        return addressBookService.page(addressBookPageQueryReqDTO);
    }

    @GetMapping("/{id}")
    @ApiOperation("地址簿详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "地址簿id", required = true, dataTypeClass = Long.class)
    })
    public AddressBookResDTO findById(@PathVariable("id") Long id) {
        return addressBookService.findById(id);
    }

    @PutMapping("/{id}")
    @ApiOperation("修改地址簿")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "地址簿id", required = true, dataTypeClass = Long.class)
    })
    public void update(@PathVariable("id") Long id, @RequestBody @Validated AddressBookUpsertReqDTO addressBookUpsertReqDTO) {
        addressBookService.update(id, addressBookUpsertReqDTO);
    }

    @DeleteMapping("/batch")
    @ApiOperation("地址簿批量删除")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "ids", value = "地址簿id列表", required = true, dataTypeClass = List.class)
    })
    public void batchDelete(@RequestBody List<Long> ids) {
        addressBookService.batchDelete(ids);
    }

    @PutMapping("/default")
    @ApiOperation("设置/取消默认地址")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "flag", value = "是否为默认地址，0：否，1：是", required = true, dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "id", value = "地址簿id", required = true, dataTypeClass = Long.class)
    })
    public void setDefault(@RequestParam("flag") Integer flag, @RequestParam("id") Long id) {
        addressBookService.setDefault(flag, id);
    }

    @GetMapping("/defaultAddress")
    @ApiOperation("获取默认地址")
    public AddressBookResDTO getDefaultAddress() {
        return addressBookService.getDefaultAddress();
    }
}
