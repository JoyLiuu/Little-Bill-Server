package com.wxaccounting.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wxaccounting.dto.*;
import com.wxaccounting.entity.Record;

import java.time.LocalDate;
import java.util.List;

public interface RecordService extends IService<Record> {
    List<Record> getTodayRecords(Long userId);
    List<Record> getCurrentMonthRecords(Long userId);
    List<Record> getMonthRecords(Long userId, int year, int month);
    List<Record> getDateRecords(Long userId, LocalDate date);
    List<CategoryStatDTO> getCategoryStats(Long userId, Integer year, Integer month);
    List<DailyStatDTO> getDailyStats(Long userId, int year, int month);
    List<MonthlyStatDTO> getMonthlyStats(Long userId, int year);
    StatisticsDTO getStatistics(Long userId, Integer year, Integer month);
}
