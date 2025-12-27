package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog addAttendanceLog(AttendanceLog log);
    AttendanceLog updateAttendanceLog(Long id, AttendanceLog log);
    List<AttendanceLog> getAllAttendanceLogs();
}
