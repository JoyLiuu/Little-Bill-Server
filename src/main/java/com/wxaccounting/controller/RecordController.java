package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.dto.*;
import com.wxaccounting.entity.Record;
import com.wxaccounting.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/record")
public class RecordController {

    @Autowired
    private RecordService recordService;

    @GetMapping("/list")
    public Result<List<Record>> list(@RequestParam Long userId,
                                     @RequestParam(required = false) Integer year,
                                     @RequestParam(required = false) Integer month,
                                     @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<Record> records;
        if (date != null) {
            records = recordService.getDateRecords(userId, date);
        } else if (year != null && month != null) {
            records = recordService.getMonthRecords(userId, year, month);
        } else {
            records = recordService.getCurrentMonthRecords(userId);
        }
        return Result.success(records);
    }

    @GetMapping("/today")
    public Result<List<Record>> getTodayRecords(@RequestParam Long userId) {
        List<Record> records = recordService.getTodayRecords(userId);
        return Result.success(records);
    }

    @PostMapping
    public Result<Record> add(@RequestBody Record record) {
        recordService.save(record);
        return Result.success(record);
    }

    @PutMapping("/{id}")
    public Result<Record> update(@PathVariable Long id, @RequestBody Record record) {
        record.setId(id);
        recordService.updateById(record);
        return Result.success(record);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        recordService.removeById(id);
        return Result.success();
    }

    @GetMapping("/statistics/category")
    public Result<List<CategoryStatDTO>> getCategoryStats(@RequestParam Long userId,
                                                          @RequestParam(required = false) Integer year,
                                                          @RequestParam(required = false) Integer month) {
        List<CategoryStatDTO> stats = recordService.getCategoryStats(userId, year, month);
        return Result.success(stats);
    }

    @GetMapping("/statistics/daily")
    public Result<List<DailyStatDTO>> getDailyStats(@RequestParam Long userId,
                                                    @RequestParam int year,
                                                    @RequestParam int month) {
        List<DailyStatDTO> stats = recordService.getDailyStats(userId, year, month);
        return Result.success(stats);
    }

    @GetMapping("/statistics/monthly")
    public Result<List<MonthlyStatDTO>> getMonthlyStats(@RequestParam Long userId,
                                                        @RequestParam int year) {
        List<MonthlyStatDTO> stats = recordService.getMonthlyStats(userId, year);
        return Result.success(stats);
    }

    @GetMapping("/statistics")
    public Result<StatisticsDTO> getStatistics(@RequestParam Long userId,
                                              @RequestParam(required = false) Integer year,
                                              @RequestParam(required = false) Integer month) {
        StatisticsDTO statistics = recordService.getStatistics(userId, year, month);
        return Result.success(statistics);
    }
}
