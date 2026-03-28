package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DailyStatDTO {
    private LocalDate date;
    private BigDecimal expense;
    private BigDecimal income;
}
