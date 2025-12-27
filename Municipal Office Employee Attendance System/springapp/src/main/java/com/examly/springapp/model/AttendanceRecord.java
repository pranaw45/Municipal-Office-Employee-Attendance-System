package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AttendanceRecord {
    
    @Id
    private Long attendanceRecordId;

    public AttendanceRecord(){
        //default Constructor
    }

    public void setAttendanceRecordId(Long attendanceRecordId){
        this.attendanceRecordId=attendanceRecordId;
    }
    public Long getAttendanceRecordId(){
        return attendanceRecordId;
    }
}
