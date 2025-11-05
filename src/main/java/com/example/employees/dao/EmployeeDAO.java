package com.example.employees.dao;

import java.util.List;

import com.example.employees.entity.Employee;

public interface EmployeeDAO {

    List<Employee> findAll();

}
