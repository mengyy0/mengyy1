package com.jzo2o.orders.manager.model.dto.response;

import com.jzo2o.orders.base.model.domain.OrdersSeize;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@ApiModel("抢单列表")
@NoArgsConstructor
@AllArgsConstructor
public class OrdersSeizeListResDTO implements Serializable {

    @ApiModelProperty("抢单列表")
    private List<OrdersSeize> ordersSeizes;
}
