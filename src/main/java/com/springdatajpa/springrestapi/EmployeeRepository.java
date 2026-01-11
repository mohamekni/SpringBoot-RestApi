package com.springdatajpa.springrestapi;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springdatajpa.springrestapi.models.Employee;


public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

}
