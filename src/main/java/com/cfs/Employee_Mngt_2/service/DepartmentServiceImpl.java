package com.cfs.Employee_Mngt_2.service;

import com.cfs.Employee_Mngt_2.entity.Department;
import com.cfs.Employee_Mngt_2.exception.ResourceNotFoundException;
import com.cfs.Employee_Mngt_2.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService{

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartment() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Department not found with id "+id));
    }
}
