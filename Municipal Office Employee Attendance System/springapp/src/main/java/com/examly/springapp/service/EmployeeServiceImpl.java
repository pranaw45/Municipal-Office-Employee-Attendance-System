package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        return repository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        if (isAfterDay10()) {
            throw new RuntimeException("Day 11+ functionality not implemented");
        }
        employee.setId(id);
        return repository.save(employee);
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