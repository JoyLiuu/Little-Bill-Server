package com.wxaccounting.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxaccounting.entity.FundOperation;
import com.wxaccounting.entity.FundPool;
import com.wxaccounting.mapper.FundOperationMapper;
import com.wxaccounting.mapper.FundPoolMapper;
import com.wxaccounting.service.FundPoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FundPoolServiceImpl extends ServiceImpl<FundPoolMapper, FundPool> implements FundPoolService {

    @Autowired
    private FundOperationMapper fundOperationMapper;

    @Override
    public List<FundPool> getUserFunds(Long userId) {
        LambdaQueryWrapper<FundPool> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundPool::getUserId, userId)
               .eq(FundPool::getDeleted, 0)
               .orderByDesc(FundPool::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<FundPool> getActiveFunds(Long userId) {
        LambdaQueryWrapper<FundPool> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundPool::getUserId, userId)
               .eq(FundPool::getStatus, "active")
               .eq(FundPool::getDeleted, 0);
        return list(wrapper);
    }

    @Override
    public List<FundPool> getCompletedFunds(Long userId) {
        LambdaQueryWrapper<FundPool> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundPool::getUserId, userId)
               .eq(FundPool::getStatus, "completed")
               .eq(FundPool::getDeleted, 0);
        return list(wrapper);
    }

    @Override
    public BigDecimal getTotalInvested(Long userId) {
        LambdaQueryWrapper<FundPool> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundPool::getUserId, userId)
               .eq(FundPool::getDeleted, 0);
        List<FundPool> funds = list(wrapper);
        return funds.stream()
                .map(FundPool::getCurrentAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    @Transactional
    public boolean deposit(Long fundId, BigDecimal amount, String remark) {
        FundPool fund = getById(fundId);
        if (fund == null) {
            return false;
        }

        BigDecimal newAmount = fund.getCurrentAmount().add(amount);
        fund.setCurrentAmount(newAmount);
        
        if (newAmount.compareTo(fund.getTargetAmount()) >= 0) {
            fund.setStatus("completed");
        }
        
        fund.setUpdateTime(LocalDateTime.now());
        updateById(fund);

        FundOperation operation = new FundOperation();
        operation.setFundId(fundId);
        operation.setType("deposit");
        operation.setAmount(amount);
        operation.setOperationDate(LocalDate.now());
        operation.setRemark(remark);
        operation.setCreateTime(LocalDateTime.now());
        operation.setUpdateTime(LocalDateTime.now());
        operation.setDeleted(0);
        fundOperationMapper.insert(operation);

        return true;
    }

    @Override
    @Transactional
    public boolean withdraw(Long fundId, BigDecimal amount, String remark) {
        FundPool fund = getById(fundId);
        if (fund == null || fund.getCurrentAmount().compareTo(amount) < 0) {
            return false;
        }

        BigDecimal newAmount = fund.getCurrentAmount().subtract(amount);
        fund.setCurrentAmount(newAmount);
        
        if (newAmount.compareTo(fund.getTargetAmount()) < 0 && "completed".equals(fund.getStatus())) {
            fund.setStatus("active");
        }
        
        fund.setUpdateTime(LocalDateTime.now());
        updateById(fund);

        FundOperation operation = new FundOperation();
        operation.setFundId(fundId);
        operation.setType("withdraw");
        operation.setAmount(amount);
        operation.setOperationDate(LocalDate.now());
        operation.setRemark(remark);
        operation.setCreateTime(LocalDateTime.now());
        operation.setUpdateTime(LocalDateTime.now());
        operation.setDeleted(0);
        fundOperationMapper.insert(operation);

        return true;
    }

    @Override
    public BigDecimal getYearDepositTotal(int year) {
        return baseMapper.sumDepositByYear(year);
    }

    @Override
    public BigDecimal getYearDepositTotalByFund(Long fundId, int year) {
        return baseMapper.sumDepositByFundAndYear(fundId, year);
    }
}
