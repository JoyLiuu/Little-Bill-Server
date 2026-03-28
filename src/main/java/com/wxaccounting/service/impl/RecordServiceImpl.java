package com.wxaccounting.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxaccounting.dto.*;
import com.wxaccounting.entity.Record;
import com.wxaccounting.mapper.RecordMapper;
import com.wxaccounting.service.RecordService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecordServiceImpl extends ServiceImpl<RecordMapper, Record> implements RecordService {

    @Override
    public List<Record> getTodayRecords(Long userId) {
        return getDateRecords(userId, LocalDate.now());
    }

    @Override
    public List<Record> getCurrentMonthRecords(Long userId) {
        return getMonthRecords(userId, LocalDate.now().getYear(), LocalDate.now().getMonthValue());
    }

    @Override
    public List<Record> getMonthRecords(Long userId, int year, int month) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        
        LambdaQueryWrapper<Record> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Record::getUserId, userId)
               .eq(Record::getDeleted, 0)
               .between(Record::getRecordDate, startDate, endDate)
               .orderByDesc(Record::getRecordDate)
               .orderByDesc(Record::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<Record> getDateRecords(Long userId, LocalDate date) {
        LambdaQueryWrapper<Record> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Record::getUserId, userId)
               .eq(Record::getRecordDate, date)
               .eq(Record::getDeleted, 0)
               .orderByDesc(Record::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<CategoryStatDTO> getCategoryStats(Long userId, Integer year, Integer month) {
        LambdaQueryWrapper<Record> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Record::getUserId, userId)
               .eq(Record::getDeleted, 0)
               .eq(Record::getType, "expense");
        
        if (year != null && month != null) {
            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
            wrapper.between(Record::getRecordDate, startDate, endDate);
        }
        
        List<Record> records = list(wrapper);
        
        Map<String, CategoryStatDTO> statsMap = new HashMap<>();
        BigDecimal total = records.stream()
            .map(Record::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        for (Record record : records) {
            CategoryStatDTO stat = statsMap.computeIfAbsent(record.getCategoryId(), k -> {
                CategoryStatDTO s = new CategoryStatDTO();
                s.setCategoryId(record.getCategoryId());
                s.setCategoryName(record.getCategoryName());
                s.setCategoryIcon(record.getCategoryIcon());
                s.setCategoryColor(record.getCategoryColor());
                s.setAmount(BigDecimal.ZERO);
                s.setCount(0);
                return s;
            });
            stat.setAmount(stat.getAmount().add(record.getAmount()));
            stat.setCount(stat.getCount() + 1);
        }
        
        List<CategoryStatDTO> result = new ArrayList<>(statsMap.values());
        for (CategoryStatDTO stat : result) {
            if (total.compareTo(BigDecimal.ZERO) > 0) {
                int percentage = stat.getAmount()
                    .multiply(new BigDecimal("100"))
                    .divide(total, 0, RoundingMode.HALF_UP)
                    .intValue();
                stat.setPercentage(percentage);
            } else {
                stat.setPercentage(0);
            }
        }
        
        result.sort((a, b) -> b.getAmount().compareTo(a.getAmount()));
        return result;
    }

    @Override
    public List<DailyStatDTO> getDailyStats(Long userId, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        int daysInMonth = yearMonth.lengthOfMonth();
        
        List<DailyStatDTO> stats = new ArrayList<>();
        
        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = LocalDate.of(year, month, day);
            DailyStatDTO stat = new DailyStatDTO();
            stat.setDate(date);
            
            List<Record> dayRecords = getDateRecords(userId, date);
            BigDecimal expense = dayRecords.stream()
                .filter(r -> "expense".equals(r.getType()))
                .map(Record::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal income = dayRecords.stream()
                .filter(r -> "income".equals(r.getType()))
                .map(Record::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            stat.setExpense(expense);
            stat.setIncome(income);
            stats.add(stat);
        }
        
        return stats;
    }

    @Override
    public List<MonthlyStatDTO> getMonthlyStats(Long userId, int year) {
        List<MonthlyStatDTO> stats = new ArrayList<>();
        
        for (int month = 1; month <= 12; month++) {
            List<Record> monthRecords = getMonthRecords(userId, year, month);
            
            BigDecimal expense = monthRecords.stream()
                .filter(r -> "expense".equals(r.getType()))
                .map(Record::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal income = monthRecords.stream()
                .filter(r -> "income".equals(r.getType()))
                .map(Record::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            MonthlyStatDTO stat = new MonthlyStatDTO();
            stat.setYear(year);
            stat.setMonth(month);
            stat.setExpense(expense);
            stat.setIncome(income);
            stats.add(stat);
        }
        
        return stats;
    }

    @Override
    public StatisticsDTO getStatistics(Long userId, Integer year, Integer month) {
        StatisticsDTO statistics = new StatisticsDTO();
        
        List<Record> records;
        if (year != null && month != null) {
            records = getMonthRecords(userId, year, month);
        } else if (year != null) {
            records = new ArrayList<>();
            for (int m = 1; m <= 12; m++) {
                records.addAll(getMonthRecords(userId, year, m));
            }
        } else {
            LambdaQueryWrapper<Record> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Record::getUserId, userId).eq(Record::getDeleted, 0);
            records = list(wrapper);
        }
        
        BigDecimal totalExpense = records.stream()
            .filter(r -> "expense".equals(r.getType()))
            .map(Record::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalIncome = records.stream()
            .filter(r -> "income".equals(r.getType()))
            .map(Record::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        statistics.setTotalExpense(totalExpense);
        statistics.setTotalIncome(totalIncome);
        
        if (year != null && month != null) {
            statistics.setCategoryStats(getCategoryStats(userId, year, month));
            statistics.setDailyStats(getDailyStats(userId, year, month));
        }
        if (year != null) {
            statistics.setMonthlyStats(getMonthlyStats(userId, year));
        }
        
        return statistics;
    }
}
