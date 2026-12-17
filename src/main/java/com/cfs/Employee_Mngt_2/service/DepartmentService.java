package com.cfs.Employee_Mngt_2.service;

import com.cfs.Employee_Mngt_2.entity.Department;

import java.util.List;

public interface DepartmentService {

    Department saveDepartment(Department department);
    List<Department> getAllDepartment();
    Department getDepartmentById(Integer id);
}
