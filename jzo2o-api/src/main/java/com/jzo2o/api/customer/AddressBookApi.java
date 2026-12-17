package com.jzo2o.api.customer;

import com.jzo2o.api.customer.dto.response.AddressBookResDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 内部接口 - 地址薄相关接口
 *
 * @author itcast
 */
// contextId 指定 FeignClient 实例的上下文 id，如果不设置默认为类名，value 指定微服务的名称
@FeignClient(contextId = "jzo2o-customer", value = "jzo2o-customer")
public interface AddressBookApi {

    @GetMapping("/customer/inner/address-book/{id}")
    AddressBookResDTO getAddressById(@PathVariable("id") Long id);
}
