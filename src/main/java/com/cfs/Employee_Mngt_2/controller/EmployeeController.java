package com.cfs.Employee_Mngt_2.controller;


import com.cfs.Employee_Mngt_2.entity.Employee;
import com.cfs.Employee_Mngt_2.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/department/{departmentId}")
    public Employee saveEmployee(@PathVariable Integer departmentId, @RequestBody Employee employee)
    {
        return employeeService.saveEmployee(departmentId,employee);
    }

    @GetMapping
    public List<Employee> getAllEmployee()
    {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id)
    {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Integer id,@RequestBody Employee employee)
    {
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id)
    {
        employeeService.deleteEmployee(id);
        return "Employee deleted Successfully";
    }


}
