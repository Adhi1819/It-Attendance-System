package com.examly.springapp.repository;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DailyAttendanceSummaryRepository
        extends JpaRepository<DailyAttendanceSummary, Long> {

    @Query("SELECT d FROM DailyAttendanceSummary d " +
           "WHERE d.employeeCode = :empCode AND d.date BETWEEN :start AND :end")
    List<DailyAttendanceSummary> findByEmployeeCodeAndDateRange(
            String empCode, LocalDate start, LocalDate end);
}
