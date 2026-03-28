package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class StatisticsDTO {
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private List<CategoryStatDTO> categoryStats;
    private List<DailyStatDTO> dailyStats;
    private List<MonthlyStatDTO> monthlyStats;
}
