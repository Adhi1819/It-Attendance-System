package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class DailyAttendanceSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryId;

    private String employeeCode;
    private LocalDate date;
    private String status;

    // Relationships based on ER requirements
    @OneToOne(mappedBy = "dailyAttendanceSummary")
    private AttendanceLog attendanceLog;

    public DailyAttendanceSummary() {}

    public Long getSummaryId() { return summaryId; }
    public void setSummaryId(Long summaryId) { this.summaryId = summaryId; }

    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public AttendanceLog getAttendanceLog() { return attendanceLog; }
    public void setAttendanceLog(AttendanceLog attendanceLog) { this.attendanceLog = attendanceLog; }
}