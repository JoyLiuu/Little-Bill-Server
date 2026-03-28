package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.entity.FundOperation;
import com.wxaccounting.entity.FundPool;
import com.wxaccounting.service.FundOperationService;
import com.wxaccounting.service.FundPoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/fund")
public class FundPoolController {

    @Autowired
    private FundPoolService fundPoolService;

    @Autowired
    private FundOperationService fundOperationService;

    @GetMapping("/list")
    public Result<List<FundPool>> list(@RequestParam Long userId) {
        List<FundPool> funds = fundPoolService.getUserFunds(userId);
        return Result.success(funds);
    }

    @GetMapping("/active")
    public Result<List<FundPool>> getActiveFunds(@RequestParam Long userId) {
        List<FundPool> funds = fundPoolService.getActiveFunds(userId);
        return Result.success(funds);
    }

    @GetMapping("/completed")
    public Result<List<FundPool>> getCompletedFunds(@RequestParam Long userId) {
        List<FundPool> funds = fundPoolService.getCompletedFunds(userId);
        return Result.success(funds);
    }

    @GetMapping("/total-invested")
    public Result<BigDecimal> getTotalInvested(@RequestParam Long userId) {
        BigDecimal total = fundPoolService.getTotalInvested(userId);
        return Result.success(total);
    }

    @PostMapping
    public Result<FundPool> add(@RequestBody FundPool fundPool) {
        fundPoolService.save(fundPool);
        return Result.success(fundPool);
    }

    @PutMapping("/{id}")
    public Result<FundPool> update(@PathVariable Long id, @RequestBody FundPool fundPool) {
        fundPool.setId(id);
        fundPoolService.updateById(fundPool);
        return Result.success(fundPool);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        fundPoolService.removeById(id);
        return Result.success();
    }

    @PostMapping("/{id}/deposit")
    public Result<Void> deposit(@PathVariable Long id,
                                 @RequestParam BigDecimal amount,
                                 @RequestParam(required = false) String remark) {
        boolean success = fundPoolService.deposit(id, amount, remark);
        if (success) {
            return Result.success();
        } else {
            return Result.error("存入失败");
        }
    }

    @PostMapping("/{id}/withdraw")
    public Result<Void> withdraw(@PathVariable Long id,
                                  @RequestParam BigDecimal amount,
                                  @RequestParam(required = false) String remark) {
        boolean success = fundPoolService.withdraw(id, amount, remark);
        if (success) {
            return Result.success();
        } else {
            return Result.error("取出失败，余额不足或资金池不存在");
        }
    }

    @GetMapping("/{id}/operations")
    public Result<List<FundOperation>> getOperations(@PathVariable Long id) {
        List<FundOperation> operations = fundOperationService.getFundOperations(id);
        return Result.success(operations);
    }

    @GetMapping("/year-deposit-total")
    public Result<BigDecimal> getYearDepositTotal(@RequestParam int year,
                                                  @RequestParam(required = false) Long fundId) {
        BigDecimal total;
        if (fundId != null) {
            total = fundPoolService.getYearDepositTotalByFund(fundId, year);
        } else {
            total = fundPoolService.getYearDepositTotal(year);
        }
        return Result.success(total);
    }
}
