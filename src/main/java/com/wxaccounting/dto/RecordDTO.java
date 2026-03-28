package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class RecordDTO {
    private Long id;
    private BigDecimal amount;
    private String categoryId;
    private String categoryName;
    private String categoryIcon;
    private String categoryColor;
    private String type;
    private LocalDate recordDate;
    private String remark;
    private List<String> images;
    private LocalDateTime createTime;
}
