package com.jzo2o.foundations.model.domain;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class ServeSearch implements Serializable {
    private static final long serialVersionUID = -1L;
    /**服务id*/
    private Long id;
    /**服务项名称*/
    private String serveItemName;
    /**服务项id*/
    private Long serveItemId;
    /**城市代码*/
    private String cityCode;
    /**服务项排序字段*/
    private Integer serveItemSortNum;
    private String serveTypeId;
    /**服务类型名称*/
    private String serveTypeName;
    /**服务图标*/
    private String serveItemIcon;
}