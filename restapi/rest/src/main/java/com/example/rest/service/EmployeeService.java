package com.example.rest.service;

import java.util.List;

import com.example.rest.entity.Employee;

public interface EmployeeService {
    
    void addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    String updateEmployee(int id, Employee employee);

    String deleteEmployee(int id);

    //creating multiple employees in postman 

    void createMultEmp(List<Employee> employeess);
}
