package com.wxaccounting.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wxaccounting.entity.FundPool;

import java.math.BigDecimal;
import java.util.List;

public interface FundPoolService extends IService<FundPool> {
    List<FundPool> getUserFunds(Long userId);
    List<FundPool> getActiveFunds(Long userId);
    List<FundPool> getCompletedFunds(Long userId);
    BigDecimal getTotalInvested(Long userId);
    boolean deposit(Long fundId, BigDecimal amount, String remark);
    boolean withdraw(Long fundId, BigDecimal amount, String remark);
    BigDecimal getYearDepositTotal(int year);
    BigDecimal getYearDepositTotalByFund(Long fundId, int year);
}
