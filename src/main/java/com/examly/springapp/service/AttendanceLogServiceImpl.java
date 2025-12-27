package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import java.util.List;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Override
    public AttendanceLog addAttendanceLog(AttendanceLog log) {
        return attendanceLogRepository.save(log);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog log) {
        AttendanceLog existing = attendanceLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AttendanceLog not found"));
        existing.setEmployeeCode(log.getEmployeeCode());
        existing.setDate(log.getDate());
        existing.setCheckInTime(log.getCheckInTime());
        existing.setCheckOutTime(log.getCheckOutTime());
        return attendanceLogRepository.save(existing);
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }
}
