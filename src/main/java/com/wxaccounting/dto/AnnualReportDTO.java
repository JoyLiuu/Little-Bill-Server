package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class AnnualReportDTO {
    private Integer year;
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private BigDecimal fundDepositTotal;
    private List<CategoryStatDTO> categoryStats;
}
