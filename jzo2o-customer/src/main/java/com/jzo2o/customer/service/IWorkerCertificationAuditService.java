package com.jzo2o.customer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.customer.model.domain.WorkerCertificationAudit;
import com.jzo2o.customer.model.dto.request.CertificationAuditReqDTO;
import com.jzo2o.customer.model.dto.request.WorkerCertificationAuditAddReqDTO;
import com.jzo2o.customer.model.dto.request.WorkerCertificationAuditPageQueryReqDTO;
import com.jzo2o.customer.model.dto.response.RejectReasonResDTO;
import com.jzo2o.customer.model.dto.response.WorkerCertificationAuditResDTO;

/**
 * <p>
 * 服务人员认证审核表 服务类
 * </p>
 *
 * @author itcast
 */
public interface IWorkerCertificationAuditService extends IService<WorkerCertificationAudit> {

    /**
     * 服务人员提交认证申请
     *
     * @param workerCertificationAuditAddReqDTO 认证申请信息
     */
    void apply(WorkerCertificationAuditAddReqDTO workerCertificationAuditAddReqDTO);

    /**
     * 审核服务人员认证分页查询
     *
     * @param workerCertificationAuditPageQueryReqDTO 分页查询条件
     * @return 分页结果
     */
    PageResult<WorkerCertificationAuditResDTO> pageQuery(WorkerCertificationAuditPageQueryReqDTO workerCertificationAuditPageQueryReqDTO);

    /**
     * 审核服务人员认证信息
     *
     * @param id                       认证申请id
     * @param certificationAuditReqDTO 审核信息
     */
    void audit(Long id, CertificationAuditReqDTO certificationAuditReqDTO);

    /**
     * 查询当前服务人员最新的驳回原因
     *
     * @return 驳回原因
     */
    RejectReasonResDTO getRejectReason();
}
