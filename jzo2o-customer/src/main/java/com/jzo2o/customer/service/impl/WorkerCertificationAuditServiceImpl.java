package com.jzo2o.customer.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.common.expcetions.BadRequestException;
import com.jzo2o.common.model.CurrentUserInfo;
import com.jzo2o.common.model.PageResult;
import com.jzo2o.common.utils.StringUtils;
import com.jzo2o.customer.enums.CertificationStatusEnum;
import com.jzo2o.customer.mapper.WorkerCertificationAuditMapper;
import com.jzo2o.customer.model.domain.WorkerCertification;
import com.jzo2o.customer.model.domain.WorkerCertificationAudit;
import com.jzo2o.customer.model.dto.request.CertificationAuditReqDTO;
import com.jzo2o.customer.model.dto.request.WorkerCertificationAuditAddReqDTO;
import com.jzo2o.customer.model.dto.request.WorkerCertificationAuditPageQueryReqDTO;
import com.jzo2o.customer.model.dto.response.RejectReasonResDTO;
import com.jzo2o.customer.model.dto.response.WorkerCertificationAuditResDTO;
import com.jzo2o.customer.service.IWorkerCertificationAuditService;
import com.jzo2o.customer.service.IWorkerCertificationService;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.mysql.utils.PageHelperUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * <p>
 * 服务人员认证审核表 服务实现类
 * </p>
 *
 * @author itcast
 */
@Service
public class WorkerCertificationAuditServiceImpl extends ServiceImpl<WorkerCertificationAuditMapper, WorkerCertificationAudit> implements IWorkerCertificationAuditService {

    @Resource
    private IWorkerCertificationService workerCertificationService;

    /**
     * 服务人员提交认证申请
     *
     * @param workerCertificationAuditAddReqDTO 认证申请信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void apply(WorkerCertificationAuditAddReqDTO workerCertificationAuditAddReqDTO) {
        // 未传服务人员id时，取当前登录用户id
        Long serveProviderId = ObjectUtil.defaultIfNull(workerCertificationAuditAddReqDTO.getServeProviderId(), UserContext.currentUserId());

        // 新增认证审核记录，状态为认证中、未审核
        WorkerCertificationAudit audit = BeanUtil.toBean(workerCertificationAuditAddReqDTO, WorkerCertificationAudit.class);
        audit.setId(null);
        audit.setServeProviderId(serveProviderId);
        audit.setAuditStatus(0);
        audit.setCertificationStatus(CertificationStatusEnum.PROGRESSING.getStatus());
        save(audit);

        // 同步更新认证状态表为认证中
        WorkerCertification certification = BeanUtil.toBean(workerCertificationAuditAddReqDTO, WorkerCertification.class);
        certification.setId(serveProviderId);
        certification.setCertificationStatus(CertificationStatusEnum.PROGRESSING.getStatus());
        workerCertificationService.saveOrUpdate(certification);
    }

    /**
     * 审核服务人员认证分页查询
     *
     * @param workerCertificationAuditPageQueryReqDTO 分页查询条件
     * @return 分页结果
     */
    @Override
    public PageResult<WorkerCertificationAuditResDTO> pageQuery(WorkerCertificationAuditPageQueryReqDTO workerCertificationAuditPageQueryReqDTO) {
        // 未指定排序时默认按创建时间倒序
        if (StringUtils.isEmpty(workerCertificationAuditPageQueryReqDTO.getOrderBy1())
                && StringUtils.isEmpty(workerCertificationAuditPageQueryReqDTO.getOrderBy2())) {
            workerCertificationAuditPageQueryReqDTO.setOrderBy1("createTime");
            workerCertificationAuditPageQueryReqDTO.setIsAsc1(false);
        }

        LambdaQueryWrapper<WorkerCertificationAudit> queryWrapper = Wrappers.<WorkerCertificationAudit>lambdaQuery()
                .like(StringUtils.isNotEmpty(workerCertificationAuditPageQueryReqDTO.getName()), WorkerCertificationAudit::getName, workerCertificationAuditPageQueryReqDTO.getName())
                .like(StringUtils.isNotEmpty(workerCertificationAuditPageQueryReqDTO.getIdCardNo()), WorkerCertificationAudit::getIdCardNo, workerCertificationAuditPageQueryReqDTO.getIdCardNo())
                .eq(ObjectUtil.isNotNull(workerCertificationAuditPageQueryReqDTO.getAuditStatus()), WorkerCertificationAudit::getAuditStatus, workerCertificationAuditPageQueryReqDTO.getAuditStatus())
                .eq(ObjectUtil.isNotNull(workerCertificationAuditPageQueryReqDTO.getCertificationStatus()), WorkerCertificationAudit::getCertificationStatus, workerCertificationAuditPageQueryReqDTO.getCertificationStatus());

        PageResult<WorkerCertificationAudit> pageResult = PageHelperUtils.selectPage(workerCertificationAuditPageQueryReqDTO,
                () -> baseMapper.selectList(queryWrapper));
        return PageResult.of(pageResult, WorkerCertificationAuditResDTO.class);
    }

    /**
     * 审核服务人员认证信息
     *
     * @param id                       认证申请id
     * @param certificationAuditReqDTO 审核信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void audit(Long id, CertificationAuditReqDTO certificationAuditReqDTO) {
        WorkerCertificationAudit audit = getById(id);
        if (audit == null) {
            throw new BadRequestException("认证申请不存在");
        }

        Integer certificationStatus = certificationAuditReqDTO.getCertificationStatus();
        if (!ObjectUtil.equal(certificationStatus, CertificationStatusEnum.SUCCESS.getStatus())
                && !ObjectUtil.equal(certificationStatus, CertificationStatusEnum.FAIL.getStatus())) {
            throw new BadRequestException("认证状态不正确");
        }

        // 更新审核记录
        CurrentUserInfo currentUser = UserContext.currentUser();
        WorkerCertificationAudit updateAudit = new WorkerCertificationAudit();
        updateAudit.setId(id);
        updateAudit.setAuditStatus(1);
        updateAudit.setAuditorId(currentUser.getId());
        updateAudit.setAuditorName(currentUser.getName());
        updateAudit.setAuditTime(LocalDateTime.now());
        updateAudit.setCertificationStatus(certificationStatus);
        updateAudit.setRejectReason(certificationAuditReqDTO.getRejectReason());
        updateById(updateAudit);

        // 同步认证状态表
        WorkerCertification certification = BeanUtil.toBean(audit, WorkerCertification.class);
        certification.setId(audit.getServeProviderId());
        certification.setCreateTime(null);
        certification.setUpdateTime(null);
        certification.setCertificationStatus(certificationStatus);
        certification.setCertificationTime(LocalDateTime.now());
        workerCertificationService.saveOrUpdate(certification);
    }

    /**
     * 查询当前服务人员最新的驳回原因
     *
     * @return 驳回原因
     */
    @Override
    public RejectReasonResDTO getRejectReason() {
        WorkerCertificationAudit audit = lambdaQuery()
                .eq(WorkerCertificationAudit::getServeProviderId, UserContext.currentUserId())
                .eq(WorkerCertificationAudit::getCertificationStatus, CertificationStatusEnum.FAIL.getStatus())
                .orderByDesc(WorkerCertificationAudit::getAuditTime)
                .orderByDesc(WorkerCertificationAudit::getCreateTime)
                .last("limit 1")
                .one();
        return new RejectReasonResDTO(audit == null ? null : audit.getRejectReason());
    }
}
