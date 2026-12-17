package com.jzo2o.foundations.service;

import com.jzo2o.foundations.model.dto.response.ServeSimpleResDTO;

import java.util.List;

/**
 * 服务搜索
 *
 * @author itcast
 **/
public interface ISearchService {

    /**
     * 搜索服务
     *
     * @param cityCode    城市编码
     * @param keyword     关键词，匹配服务项名称、服务类型名称
     * @param serveTypeId 服务类型id
     * @return 服务简略列表
     */
    List<ServeSimpleResDTO> searchServe(String cityCode, String keyword, Long serveTypeId);
}
