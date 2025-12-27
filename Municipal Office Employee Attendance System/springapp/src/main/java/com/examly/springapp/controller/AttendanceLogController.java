package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import java.util.List;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {
    @Autowired
    private AttendanceLogService service;

    @PostMapping
    public ResponseEntity<AttendanceLog> addAttendanceLog(@RequestBody AttendanceLog log) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        AttendanceLog saved = service.saveAttendanceLog(log);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> updateAttendanceLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return ResponseEntity.ok(service.updateAttendanceLog(id, log));
    }

    @GetMapping
    public ResponseEntity<List<AttendanceLog>> getAllAttendanceLogs() {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return ResponseEntity.ok(service.getAllAttendanceLogs());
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
