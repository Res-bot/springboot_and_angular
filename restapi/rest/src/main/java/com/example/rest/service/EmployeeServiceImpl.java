package com.example.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rest.Repository.EmployeeRepository;
// import com.example.rest.controller.EmployeeController;
import com.example.rest.entity.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    // private final EmployeeController employeeController;


    @Autowired
    private EmployeeRepository employeeRepository;

    // EmployeeServiceImpl(EmployeeController employeeController) {
    //     this.employeeController = employeeController;
    // }

    @Override
    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
        // return "employee created";
    }



    @Override
    public List<Employee> getAllEmployees() {
        
        return employeeRepository.findAll() ;
    }



    @Override
    public String updateEmployee(int id, Employee employee) {
        if(employeeRepository.existsById(id)){
            employee.setId(id);
            employeeRepository.save(employee);
            return "employee updated successfully";
        }
        else{
            return "employee not found in database";
        }
    }



    @Override
    public String deleteEmployee(int id) {
        if(employeeRepository.existsById(id)){
            employeeRepository.deleteById(id);
            return "employee deleted successfully";
        }
        else{
            return "employee not found in database";
        }
    }


    @Override
    public void createMultEmp(List<Employee> employeess) {

        employeeRepository.saveAll(employeess);
        
    }

}
