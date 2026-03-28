package com.wxaccounting.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wxaccounting.entity.Budget;

import java.math.BigDecimal;

public interface BudgetService extends IService<Budget> {
    Budget getBudget(Long userId, int year, int month);
    Budget setBudget(Long userId, int year, int month, BigDecimal amount);
}
