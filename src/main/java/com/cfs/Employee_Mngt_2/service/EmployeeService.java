package com.cfs.Employee_Mngt_2.service;

import com.cfs.Employee_Mngt_2.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Integer id,Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Integer id);
    Employee updateEmployee(Integer id,Employee employee);
    void deleteEmployee(Integer id);
}
