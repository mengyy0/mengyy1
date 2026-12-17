package com.jzo2o.customer.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jzo2o.common.utils.BeanUtils;
import com.jzo2o.customer.mapper.BankAccountMapper;
import com.jzo2o.customer.model.domain.BankAccount;
import com.jzo2o.customer.model.dto.request.BankAccountUpsertReqDTO;
import com.jzo2o.customer.model.dto.response.BankAccountResDTO;
import com.jzo2o.customer.service.IBankAccountService;
import com.jzo2o.mvc.utils.UserContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 银行账户 服务实现类
 * </p>
 *
 * @author itcast
 * @since 2023-09-06
 */
@Service
public class BankAccountServiceImpl extends ServiceImpl<BankAccountMapper, BankAccount> implements IBankAccountService {

    /**
     * 新增或更新银行账号信息
     *
     * @param bankAccountUpsertReqDTO 银行账户新增或更新请求体
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void upsert(BankAccountUpsertReqDTO bankAccountUpsertReqDTO) {
        BankAccount bankAccount = BeanUtil.toBean(bankAccountUpsertReqDTO, BankAccount.class);
        // 主键存在则更新，不存在则新增
        saveOrUpdate(bankAccount);
    }

    /**
     * 获取当前登录用户的银行账号信息
     *
     * @return 银行账户信息
     */
    @Override
    public BankAccountResDTO currentUserBankAccount() {
        BankAccount bankAccount = getById(UserContext.currentUserId());
        return BeanUtils.copyBean(bankAccount, BankAccountResDTO.class);
    }
}
