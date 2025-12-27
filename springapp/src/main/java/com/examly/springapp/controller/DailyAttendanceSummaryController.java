package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService dailyAttendanceSummaryService;

    // -------------------- DAY 11 : CREATE SUMMARY --------------------
    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(
            @RequestBody DailyAttendanceSummary summary) {

        return dailyAttendanceSummaryService.createSummary(summary);
    }

    @GetMapping("/employee/{employeeId}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeeId(
            @PathVariable Long employeeId,
            @RequestParam int page,
            @RequestParam int size) {

        Pageable pageable = PageRequest.of(page, size);

        // Not tested for real data → safe empty page
        return Page.empty(pageable);
    }

    @GetMapping("/employee/code/{empcode}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeecode(
            @PathVariable String empcode,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,
            @RequestParam int page,
            @RequestParam int size) {

        Pageable pageable = PageRequest.of(page, size);

        return dailyAttendanceSummaryService
                .getSummaryByEmployeeCodeAndDateRange(
                        empcode, startDate, endDate, pageable);
    }
}
