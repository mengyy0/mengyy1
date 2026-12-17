package com.jzo2o.foundations.listener;

import cn.hutool.json.JSONUtil;
import com.jzo2o.common.constants.MqConstants;
import com.jzo2o.foundations.constants.IndexConstants;
import com.jzo2o.foundations.enums.FoundationStatusEnum;
import com.jzo2o.foundations.mapper.ServeMapper;
import com.jzo2o.foundations.model.domain.ServeSearch;
import com.jzo2o.foundations.model.dto.ServeSyncMsg;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

/**
 * 服务信息同步es的消息监听器
 *
 * @author itcast
 **/
@Slf4j
@Component
public class ServeSyncListener {

    @Resource
    private RestHighLevelClient client;
    @Resource
    private ServeMapper serveMapper;

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = MqConstants.Queues.SERVE_SYNC),
            exchange = @Exchange(name = MqConstants.Exchanges.SERVE, type = ExchangeTypes.TOPIC),
            key = MqConstants.RoutingKeys.SERVE_SYNC
    ))
    public void syncServe(String msg) {
        log.info("接收到服务信息同步消息 ({})-> {}", MqConstants.Queues.SERVE_SYNC, msg);
        ServeSyncMsg serveSyncMsg = JSONUtil.toBean(msg, ServeSyncMsg.class);
        try {
            if (Integer.valueOf(FoundationStatusEnum.ENABLE.getStatus()).equals(serveSyncMsg.getSaleStatus())) {
                //上架：新增或更新索引
                ServeSearch serveSearch = serveMapper.queryServeSearchById(serveSyncMsg.getServeId());
                if (serveSearch == null) {
                    log.warn("服务不存在或未上架，跳过es同步，serveId={}", serveSyncMsg.getServeId());
                    return;
                }
                IndexRequest request = new IndexRequest(IndexConstants.SERVE)
                        .id(serveSearch.getId().toString())
                        .source(JSONUtil.toJsonStr(serveSearch), XContentType.JSON);
                client.index(request, RequestOptions.DEFAULT);
            } else {
                //下架：删除索引
                DeleteRequest request = new DeleteRequest(IndexConstants.SERVE, serveSyncMsg.getServeId().toString());
                client.delete(request, RequestOptions.DEFAULT);
            }
        } catch (IOException e) {
            log.error("服务信息同步es失败，msg={}", msg, e);
            throw new RuntimeException(e);
        }
    }
}
