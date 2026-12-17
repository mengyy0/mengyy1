package com.jzo2o.customer.model.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * <p>
 * 银行账户新增或更新请求体
 * </p>
 *
 * @author itcast
 * @since 2023-09-06
 */
@Data
@ApiModel("银行账户新增或更新请求体")
public class BankAccountUpsertReqDTO implements Serializable {

    /**
     * 服务人员/机构id
     */
    @ApiModelProperty(value = "服务人员/机构id", required = false)
    private Long id;

    /**
     * 类型，2：服务人员，3：服务机构
     */
    @ApiModelProperty(value = "类型，2：服务人员，3：服务机构", required = false)
    private Integer type;

    /**
     * 户名
     */
    @NotNull(message = "户名不能为空")
    @ApiModelProperty(value = "户名", required = true)
    private String name;

    /**
     * 银行名称
     */
    @NotNull(message = "银行名称不能为空")
    @ApiModelProperty(value = "银行名称", required = true)
    private String bankName;

    /**
     * 省
     */
    @NotNull(message = "省份不能为空")
    @ApiModelProperty(value = "省", required = true)
    private String province;

    /**
     * 市
     */
    @NotNull(message = "市不能为空")
    @ApiModelProperty(value = "市", required = true)
    private String city;

    /**
     * 区
     */
    @NotNull(message = "区不能为空")
    @ApiModelProperty(value = "区", required = true)
    private String district;

    /**
     * 网点
     */
    @NotNull(message = "网点不能为空")
    @ApiModelProperty(value = "网点", required = true)
    private String branch;

    /**
     * 银行账号
     */
    @NotNull(message = "银行账号不能为空")
    @ApiModelProperty(value = "银行账号", required = true)
    private String account;

    /**
     * 开户证明
     */
    @NotNull(message = "开户证明不能为空")
    @ApiModelProperty(value = "开户证明", required = true)
    private String accountCertification;
}
