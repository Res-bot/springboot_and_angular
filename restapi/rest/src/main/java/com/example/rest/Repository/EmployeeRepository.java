package com.example.rest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rest.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    
}
