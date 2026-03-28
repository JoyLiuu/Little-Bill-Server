package com.wxaccounting.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxaccounting.entity.Record;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface RecordMapper extends BaseMapper<Record> {

    @Select("SELECT COALESCE(SUM(amount), 0) FROM record WHERE user_id = #{userId} AND type = 'expense' AND deleted = 0 " +
            "AND YEAR(record_date) = #{year} AND MONTH(record_date) = #{month}")
    BigDecimal sumExpenseByMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);

    @Select("SELECT COALESCE(SUM(amount), 0) FROM record WHERE user_id = #{userId} AND type = 'income' AND deleted = 0 " +
            "AND YEAR(record_date) = #{year} AND MONTH(record_date) = #{month}")
    BigDecimal sumIncomeByMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);

    @Select("SELECT * FROM record WHERE user_id = #{userId} AND deleted = 0 " +
            "AND YEAR(record_date) = #{year} AND MONTH(record_date) = #{month} " +
            "ORDER BY record_date DESC, create_time DESC")
    List<Record> selectByMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);

    @Select("SELECT * FROM record WHERE user_id = #{userId} AND deleted = 0 AND record_date = #{date} " +
            "ORDER BY create_time DESC")
    List<Record> selectByDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
