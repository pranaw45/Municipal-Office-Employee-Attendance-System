package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String empCode;
    private String name;
    private String email;
    private String department;

    public Employee(){
        // default constructor
    }
    
    public void setId(Long id){
        this.id=id;
    }
    public Long getId(){
        return id;
    }

    public void setEmpCode(String empCode){
        this.empCode=empCode;
    }
    public String getEmpCode(){
        return empCode;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }

    public void setDepartment(String department){
        this.department=department;
    }
    public String getDepartment(){
        return department;
    }

    // Legacy getters/setters for backward compatibility
    public void setEmployeeId(Long employeeId){
        this.id=employeeId;
    }
    public Long getEmployeeId(){
        return id;
    }

    public void setEmployeeCode(String employeeCode){
        this.empCode=employeeCode;
    }
    public String getEmployeeCode(){
        return empCode;
    }

    public void setEmployeeName(String employeeName){
        this.name=employeeName;
    }
    public String getEmployeeName(){
        return name;
    }
}
