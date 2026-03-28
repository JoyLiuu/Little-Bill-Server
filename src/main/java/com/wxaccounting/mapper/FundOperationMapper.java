package com.wxaccounting.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxaccounting.entity.FundOperation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface FundOperationMapper extends BaseMapper<FundOperation> {

    @Select("SELECT * FROM fund_operation WHERE fund_id = #{fundId} AND deleted = 0 ORDER BY create_time DESC")
    List<FundOperation> selectByFundId(@Param("fundId") Long fundId);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM fund_operation WHERE type = 'deposit' AND deleted = 0 " +
            "AND YEAR(operation_date) = #{year}")
    BigDecimal sumDepositByYear(@Param("year") int year);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM fund_operation WHERE type = 'deposit' AND deleted = 0 " +
            "AND fund_id = #{fundId} AND YEAR(operation_date) = #{year}")
    BigDecimal sumDepositByFundAndYear(@Param("fundId") Long fundId, @Param("year") int year);
}
