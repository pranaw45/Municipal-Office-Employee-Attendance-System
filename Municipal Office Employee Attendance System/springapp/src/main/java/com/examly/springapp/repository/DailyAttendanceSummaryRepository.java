package com.examly.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.DailyAttendanceSummary;
import java.time.LocalDate;

@Repository
public interface DailyAttendanceSummaryRepository extends JpaRepository<DailyAttendanceSummary, Long>{
    Page<DailyAttendanceSummary> findByEmployeeId(Long employeeId, Pageable pageable);
    
    @Query("SELECT d FROM DailyAttendanceSummary d WHERE d.employeeCode = :empCode AND d.date BETWEEN :startDate AND :endDate")
    Page<DailyAttendanceSummary> findByEmployeeCodeAndDateBetween(@Param("empCode") String empCode, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate, Pageable pageable);
    
}