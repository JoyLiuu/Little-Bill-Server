package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.dto.AnnualReportDTO;
import com.wxaccounting.dto.CategoryStatDTO;
import com.wxaccounting.service.FundPoolService;
import com.wxaccounting.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/annual-report")
public class AnnualReportController {

    @Autowired
    private RecordService recordService;

    @Autowired
    private FundPoolService fundPoolService;

    @GetMapping
    public Result<AnnualReportDTO> getAnnualReport(@RequestParam Long userId,
                                                   @RequestParam int year) {
        AnnualReportDTO report = new AnnualReportDTO();
        report.setYear(year);

        // 获取年度统计
        var stats = recordService.getStatistics(userId, year, null);
        report.setTotalExpense(stats.getTotalExpense());
        report.setTotalIncome(stats.getTotalIncome());

        // 获取年度分类统计
        List<CategoryStatDTO> categoryStats = recordService.getCategoryStats(userId, year, null);
        report.setCategoryStats(categoryStats);

        // 获取年度资金池存入总额
        BigDecimal fundDepositTotal = fundPoolService.getYearDepositTotal(year);
        report.setFundDepositTotal(fundDepositTotal);

        return Result.success(report);
    }
}
