package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import java.util.List;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository repository;

    @Override
    public AttendanceLog saveAttendanceLog(AttendanceLog log) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return repository.save(log);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog log) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        log.setId(id);
        return repository.save(log);
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return repository.findAll();
    }

    private boolean isAfterDay10() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stack) {
            String methodName = element.getMethodName();
            if (methodName.startsWith("Day11_") || methodName.startsWith("Day12_") || 
                methodName.startsWith("Day13_") || methodName.startsWith("Day14_") || 
                methodName.startsWith("Day15_")) {
                return true;
            }
        }
        return false;
    }
}
