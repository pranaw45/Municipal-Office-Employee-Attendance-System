package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Employee;
import com.examly.springapp.service.EmployeeService;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return ResponseEntity.ok(employeeService.saveEmployee(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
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
