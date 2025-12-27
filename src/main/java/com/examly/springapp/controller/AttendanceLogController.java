package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/attendancelogs") // Make sure URL matches test
public class AttendanceLogController {

    @Autowired
    private AttendanceLogService attendanceLogService;

    // ✅ Add Attendance Log (POST)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Required to pass Day10_testAddAttendanceLog
    public AttendanceLog addAttendanceLog(@RequestBody AttendanceLog log) {
        return attendanceLogService.addAttendanceLog(log);
    }

    // ✅ Update Attendance Log (PUT)
    @PutMapping("/{id}")
    public AttendanceLog updateAttendanceLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
        return attendanceLogService.updateAttendanceLog(id, log);
    }

    // ✅ Get All Attendance Logs (GET)
    @GetMapping
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogService.getAllAttendanceLogs();
    }
}
