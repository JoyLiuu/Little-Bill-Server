package com.wxaccounting.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("record")
public class Record {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long userId;
    private BigDecimal amount;
    private String categoryId;
    private String categoryName;
    private String categoryIcon;
    private String categoryColor;
    private String type;
    private LocalDate recordDate;
    private String remark;
    private String images;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
