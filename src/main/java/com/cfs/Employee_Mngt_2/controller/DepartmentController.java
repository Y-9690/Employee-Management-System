package com.cfs.Employee_Mngt_2.controller;


import com.cfs.Employee_Mngt_2.entity.Department;
import com.cfs.Employee_Mngt_2.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Department saveDepartment(@RequestBody Department department)
    {
        return departmentService.saveDepartment(department);
    }

    @GetMapping
    public List<Department> getAllDepartments()
    {
        return departmentService.getAllDepartment();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id)
    {
        return departmentService.getDepartmentById(id);
    }
}
