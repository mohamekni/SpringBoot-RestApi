package com.springdatajpa.springrestapi.controller;

import com.springdatajpa.springrestapi.EmployeeRepository;
import com.springdatajpa.springrestapi.models.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {
    @Autowired
    EmployeeRepository employeeRepository;
    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        List<Employee> employees = employeeRepository.findAll();
        return employees;
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable int id){
        Employee employee = employeeRepository.findById(id).get();
        return employee;
    }
    @PostMapping("/employee/add")
        public void addEmployee(@RequestBody Employee employee){
            employeeRepository.save(employee);
    }

    @PutMapping("/employee/update/{id}")
    public Employee updateEmployee(@PathVariable int id){
       Employee employee =  employeeRepository.findById(id).get();
        employee.setFirstName("Mohamed");
        employee.setEmail("Rahmeheyy@gmail.com");

        return employee;

    }
    @DeleteMapping("/employee/delete/{id}")
    public void removeEmployee(@PathVariable int id){
        Employee employee = employeeRepository.findById(id).get();
        employeeRepository.delete(employee);
    }

}
