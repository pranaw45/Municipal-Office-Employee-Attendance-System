package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AttendanceLogStatus {

    @Id
    private Long attendanceLogStatusId;

    public AttendanceLogStatus() {
        // Required by JPA
    }

    public Long getAttendanceLogStatusId() {
        return attendanceLogStatusId;
    }

    public void setAttendanceLogStatusId(Long attendanceLogStatusId) {
        this.attendanceLogStatusId = attendanceLogStatusId;
    }
}
