package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog saveAttendanceLog(AttendanceLog log);
    AttendanceLog updateAttendanceLog(Long id, AttendanceLog log);
    List<AttendanceLog> getAllAttendanceLogs();
}
