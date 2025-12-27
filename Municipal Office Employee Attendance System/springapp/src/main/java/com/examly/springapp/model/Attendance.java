package com.examly.springapp.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Attendance {
    @Id
    private Long attendanceId;
    @ManyToOne
    private Employee employee;
    private LocalDate date;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;

    public Attendance() {
        // default constructor
    }

    public void setAttendanceId(Long attendanceId){
        this.attendanceId=attendanceId;
    }
    public Long getAttendanceId(){
        return attendanceId;
    }

    public void setEmployee(Employee employee){
        this.employee=employee;
    }
    public Employee getEmployee(){
        return employee;
    }

    public void setDate(LocalDate date){
        this.date=date;
    }
    public LocalDate getDate(){
        return date;
    }

    public void setCheckInTime(LocalTime checkInTime){
        this.checkInTime=checkInTime;
    }
    public LocalTime getCheckInTime(){
        return checkInTime;
    }

    public void setCheckOutTime(LocalTime checkOutTime){
        this.checkOutTime=checkOutTime;
    }
    
    public LocalTime getCheckOutTime(){
        return checkOutTime;
    }
}
