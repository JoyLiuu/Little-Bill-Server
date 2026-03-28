package com.wxaccounting.controller;

import com.wxaccounting.common.Result;
import com.wxaccounting.dto.StatisticsDTO;
import com.wxaccounting.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Autowired
    private RecordService recordService;

    @GetMapping
    public Result<StatisticsDTO> getStatistics(@RequestParam Long userId,
                                              @RequestParam(required = false) Integer year,
                                              @RequestParam(required = false) Integer month) {
        StatisticsDTO statistics = recordService.getStatistics(userId, year, month);
        return Result.success(statistics);
    }
}
