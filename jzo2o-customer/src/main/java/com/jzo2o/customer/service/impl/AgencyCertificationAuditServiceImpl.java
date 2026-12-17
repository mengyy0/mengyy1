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
import com.jzo2o.customer.mapper.AgencyCertificationAuditMapper;
import com.jzo2o.customer.model.domain.AgencyCertification;
import com.jzo2o.customer.model.domain.AgencyCertificationAudit;
import com.jzo2o.customer.model.dto.request.AgencyCertificationAuditAddReqDTO;
import com.jzo2o.customer.model.dto.request.AgencyCertificationAuditPageQueryReqDTO;
import com.jzo2o.customer.model.dto.request.CertificationAuditReqDTO;
import com.jzo2o.customer.model.dto.response.AgencyCertificationAuditResDTO;
import com.jzo2o.customer.model.dto.response.RejectReasonResDTO;
import com.jzo2o.customer.service.IAgencyCertificationAuditService;
import com.jzo2o.customer.service.IAgencyCertificationService;
import com.jzo2o.mvc.utils.UserContext;
import com.jzo2o.mysql.utils.PageHelperUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * <p>
 * 机构认证审核表 服务实现类
 * </p>
 *
 * @author itcast
 */
@Service
public class AgencyCertificationAuditServiceImpl extends ServiceImpl<AgencyCertificationAuditMapper, AgencyCertificationAudit> implements IAgencyCertificationAuditService {

    @Resource
    private IAgencyCertificationService agencyCertificationService;

    /**
     * 机构提交认证申请
     *
     * @param agencyCertificationAuditAddReqDTO 认证申请信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void apply(AgencyCertificationAuditAddReqDTO agencyCertificationAuditAddReqDTO) {
        // 未传机构id时，取当前登录用户id
        Long serveProviderId = ObjectUtil.defaultIfNull(agencyCertificationAuditAddReqDTO.getServeProviderId(), UserContext.currentUserId());

        // 新增认证审核记录，状态为认证中、未审核
        AgencyCertificationAudit audit = BeanUtil.toBean(agencyCertificationAuditAddReqDTO, AgencyCertificationAudit.class);
        audit.setId(null);
        audit.setServeProviderId(serveProviderId);
        audit.setAuditStatus(0);
        audit.setCertificationStatus(CertificationStatusEnum.PROGRESSING.getStatus());
        save(audit);

        // 同步更新认证状态表为认证中
        AgencyCertification certification = BeanUtil.toBean(agencyCertificationAuditAddReqDTO, AgencyCertification.class);
        certification.setId(serveProviderId);
        certification.setCertificationStatus(CertificationStatusEnum.PROGRESSING.getStatus());
        agencyCertificationService.saveOrUpdate(certification);
    }

    /**
     * 审核机构认证分页查询
     *
     * @param agencyCertificationAuditPageQueryReqDTO 分页查询条件
     * @return 分页结果
     */
    @Override
    public PageResult<AgencyCertificationAuditResDTO> pageQuery(AgencyCertificationAuditPageQueryReqDTO agencyCertificationAuditPageQueryReqDTO) {
        // 未指定排序时默认按创建时间倒序
        if (StringUtils.isEmpty(agencyCertificationAuditPageQueryReqDTO.getOrderBy1())
                && StringUtils.isEmpty(agencyCertificationAuditPageQueryReqDTO.getOrderBy2())) {
            agencyCertificationAuditPageQueryReqDTO.setOrderBy1("createTime");
            agencyCertificationAuditPageQueryReqDTO.setIsAsc1(false);
        }

        LambdaQueryWrapper<AgencyCertificationAudit> queryWrapper = Wrappers.<AgencyCertificationAudit>lambdaQuery()
                .like(StringUtils.isNotEmpty(agencyCertificationAuditPageQueryReqDTO.getName()), AgencyCertificationAudit::getName, agencyCertificationAuditPageQueryReqDTO.getName())
                .like(StringUtils.isNotEmpty(agencyCertificationAuditPageQueryReqDTO.getLegalPersonName()), AgencyCertificationAudit::getLegalPersonName, agencyCertificationAuditPageQueryReqDTO.getLegalPersonName())
                .eq(ObjectUtil.isNotNull(agencyCertificationAuditPageQueryReqDTO.getAuditStatus()), AgencyCertificationAudit::getAuditStatus, agencyCertificationAuditPageQueryReqDTO.getAuditStatus())
                .eq(ObjectUtil.isNotNull(agencyCertificationAuditPageQueryReqDTO.getCertificationStatus()), AgencyCertificationAudit::getCertificationStatus, agencyCertificationAuditPageQueryReqDTO.getCertificationStatus());

        PageResult<AgencyCertificationAudit> pageResult = PageHelperUtils.selectPage(agencyCertificationAuditPageQueryReqDTO,
                () -> baseMapper.selectList(queryWrapper));
        return PageResult.of(pageResult, AgencyCertificationAuditResDTO.class);
    }

    /**
     * 审核机构认证信息
     *
     * @param id                       认证申请id
     * @param certificationAuditReqDTO 审核信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void audit(Long id, CertificationAuditReqDTO certificationAuditReqDTO) {
        AgencyCertificationAudit audit = getById(id);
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
        AgencyCertificationAudit updateAudit = new AgencyCertificationAudit();
        updateAudit.setId(id);
        updateAudit.setAuditStatus(1);
        updateAudit.setAuditorId(currentUser.getId());
        updateAudit.setAuditorName(currentUser.getName());
        updateAudit.setAuditTime(LocalDateTime.now());
        updateAudit.setCertificationStatus(certificationStatus);
        updateAudit.setRejectReason(certificationAuditReqDTO.getRejectReason());
        updateById(updateAudit);

        // 同步认证状态表
        AgencyCertification certification = BeanUtil.toBean(audit, AgencyCertification.class);
        certification.setId(audit.getServeProviderId());
        certification.setCreateTime(null);
        certification.setUpdateTime(null);
        certification.setCertificationStatus(certificationStatus);
        certification.setCertificationTime(LocalDateTime.now());
        agencyCertificationService.saveOrUpdate(certification);
    }

    /**
     * 查询当前机构最新的驳回原因
     *
     * @return 驳回原因
     */
    @Override
    public RejectReasonResDTO getRejectReason() {
        AgencyCertificationAudit audit = lambdaQuery()
                .eq(AgencyCertificationAudit::getServeProviderId, UserContext.currentUserId())
                .eq(AgencyCertificationAudit::getCertificationStatus, CertificationStatusEnum.FAIL.getStatus())
                .orderByDesc(AgencyCertificationAudit::getAuditTime)
                .orderByDesc(AgencyCertificationAudit::getCreateTime)
                .last("limit 1")
                .one();
        return new RejectReasonResDTO(audit == null ? null : audit.getRejectReason());
    }
}
