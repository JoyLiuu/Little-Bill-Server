package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MonthlyStatDTO {
    private Integer year;
    private Integer month;
    private BigDecimal expense;
    private BigDecimal income;
}
