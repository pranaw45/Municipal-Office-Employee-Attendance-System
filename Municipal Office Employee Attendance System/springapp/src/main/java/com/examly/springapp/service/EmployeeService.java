package com.examly.springapp.service;

import com.examly.springapp.model.Employee;
import java.util.List;

public interface EmployeeService {
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    Employee saveEmployee(Employee employee);
    Employee updateEmployee(Long id, Employee employee);
}
