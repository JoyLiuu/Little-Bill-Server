package com.wxaccounting.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wxaccounting.entity.Budget;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface BudgetMapper extends BaseMapper<Budget> {

    @Select("SELECT * FROM budget WHERE user_id = #{userId} AND year = #{year} AND month = #{month} AND deleted = 0")
    Budget selectByUserAndMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);
}
