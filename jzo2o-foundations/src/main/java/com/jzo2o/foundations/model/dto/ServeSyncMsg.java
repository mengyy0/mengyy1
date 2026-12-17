package com.jzo2o.foundations.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 服务信息同步消息
 *
 * @author itcast
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServeSyncMsg implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 服务id
     */
    private Long serveId;

    /**
     * 售卖状态：2-上架（新增或更新索引），1-下架（删除索引）
     */
    private Integer saleStatus;
}
