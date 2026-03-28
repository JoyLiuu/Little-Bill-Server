package com.wxaccounting.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CategoryStatDTO {
    private String categoryId;
    private String categoryName;
    private String categoryIcon;
    private String categoryColor;
    private BigDecimal amount;
    private Integer percentage;
    private Integer count;
}
