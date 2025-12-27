package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryServiceImpl
        implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    @Override
    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    @Override
    public Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(
            String empCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable) {

        return repository.findByEmployeeCodeAndDateRange(
                empCode, startDate, endDate, pageable);
    }
}
