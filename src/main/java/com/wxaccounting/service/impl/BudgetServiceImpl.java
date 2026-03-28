package com.wxaccounting.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxaccounting.entity.Budget;
import com.wxaccounting.mapper.BudgetMapper;
import com.wxaccounting.service.BudgetService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class BudgetServiceImpl extends ServiceImpl<BudgetMapper, Budget> implements BudgetService {

    @Override
    public Budget getBudget(Long userId, int year, int month) {
        LambdaQueryWrapper<Budget> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Budget::getUserId, userId)
               .eq(Budget::getYear, year)
               .eq(Budget::getMonth, month)
               .eq(Budget::getDeleted, 0);
        return getOne(wrapper);
    }

    @Override
    public Budget setBudget(Long userId, int year, int month, BigDecimal amount) {
        Budget budget = getBudget(userId, year, month);
        
        if (budget == null) {
            budget = new Budget();
            budget.setUserId(userId);
            budget.setYear(year);
            budget.setMonth(month);
            budget.setCreateTime(LocalDateTime.now());
            budget.setDeleted(0);
        }
        
        budget.setMonthlyBudget(amount);
        budget.setUpdateTime(LocalDateTime.now());
        
        saveOrUpdate(budget);
        return budget;
    }
}
