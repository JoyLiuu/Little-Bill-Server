package com.wxaccounting.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxaccounting.entity.FundPool;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface FundPoolMapper extends BaseMapper<FundPool> {

    @Select("SELECT * FROM fund_pool WHERE user_id = #{userId} AND deleted = 0 ORDER BY create_time DESC")
    List<FundPool> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT COALESCE(SUM(current_amount), 0) FROM fund_pool WHERE user_id = #{userId} AND deleted = 0")
    BigDecimal sumCurrentAmountByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM fund_pool WHERE user_id = #{userId} AND status = 'active' AND deleted = 0")
    List<FundPool> selectActiveByUserId(@Param("userId") Long userId);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM fund_operation WHERE type = 'deposit' AND deleted = 0 " +
            "AND YEAR(operation_date) = #{year}")
    BigDecimal sumDepositByYear(@Param("year") int year);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM fund_operation WHERE type = 'deposit' AND deleted = 0 " +
            "AND fund_id = #{fundId} AND YEAR(operation_date) = #{year}")
    BigDecimal sumDepositByFundAndYear(@Param("fundId") Long fundId, @Param("year") int year);
}
