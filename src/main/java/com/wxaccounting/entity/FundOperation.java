package com.wxaccounting.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("fund_operation")
public class FundOperation {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long fundId;
    private String type;
    private BigDecimal amount;
    private LocalDate operationDate;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
