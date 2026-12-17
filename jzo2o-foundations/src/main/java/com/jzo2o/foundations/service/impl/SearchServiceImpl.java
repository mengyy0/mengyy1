package com.jzo2o.foundations.service.impl;

import cn.hutool.json.JSONUtil;
import com.jzo2o.foundations.constants.IndexConstants;
import com.jzo2o.foundations.model.dto.response.ServeSimpleResDTO;
import com.jzo2o.foundations.service.ISearchService;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 服务搜索
 *
 * @author itcast
 **/
@Slf4j
@Service
public class SearchServiceImpl implements ISearchService {

    @Resource
    private RestHighLevelClient client;

    @Override
    public List<ServeSimpleResDTO> searchServe(String cityCode, String keyword, Long serveTypeId) {
        try {
            SearchRequest request = new SearchRequest(IndexConstants.SERVE);
            //构造查询
            BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
            if (StringUtils.hasText(cityCode)) {
                boolQueryBuilder.filter(QueryBuilders.termQuery("cityCode", cityCode));
            }
            if (serveTypeId != null) {
                //es中serveTypeId为字符串类型，统一转字符串查询
                boolQueryBuilder.filter(QueryBuilders.termQuery("serveTypeId", serveTypeId.toString()));
            }
            if (StringUtils.hasText(keyword)) {
                boolQueryBuilder.must(QueryBuilders.multiMatchQuery(keyword, "serveTypeName", "serveItemName"));
            }
            request.source().query(boolQueryBuilder);
            SearchResponse response = client.search(request, RequestOptions.DEFAULT);
            //解析结果
            SearchHit[] hits = response.getHits().getHits();
            List<ServeSimpleResDTO> result = new ArrayList<>();
            for (SearchHit hit : hits) {
                result.add(JSONUtil.toBean(hit.getSourceAsString(), ServeSimpleResDTO.class));
            }
            return result;
        } catch (Exception e) {
            log.error("搜索异常", e);
            return Collections.emptyList();
        }
    }
}
