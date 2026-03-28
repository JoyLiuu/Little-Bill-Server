package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class FundOperationDTO {
    private Long id;
    private Long fundId;
    private String type;
    private BigDecimal amount;
    private LocalDate operationDate;
    private String remark;
    private LocalDateTime createTime;
}
