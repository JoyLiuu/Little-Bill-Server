package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.entity.Budget;
import com.wxaccounting.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @GetMapping
    public Result<Budget> getBudget(@RequestParam Long userId,
                                     @RequestParam int year,
                                     @RequestParam int month) {
        Budget budget = budgetService.getBudget(userId, year, month);
        return Result.success(budget);
    }

    @PostMapping
    public Result<Budget> setBudget(@RequestParam Long userId,
                                   @RequestParam int year,
                                   @RequestParam int month,
                                   @RequestParam BigDecimal amount) {
        Budget budget = budgetService.setBudget(userId, year, month, amount);
        return Result.success(budget);
    }
}
