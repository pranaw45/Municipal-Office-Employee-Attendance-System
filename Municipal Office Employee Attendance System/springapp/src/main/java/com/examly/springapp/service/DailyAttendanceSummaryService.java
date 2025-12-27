package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.DailyAttendanceSummary;
import java.time.LocalDate;

public interface DailyAttendanceSummaryService{
    Page<DailyAttendanceSummary> getSummaryByEmployeeId(Long employeeId, Pageable pageable);
    Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable);
    DailyAttendanceSummary createSummary(DailyAttendanceSummary summary);
}