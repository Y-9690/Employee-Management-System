package com.cfs.Employee_Mngt_2.service;

import com.cfs.Employee_Mngt_2.entity.Department;
import com.cfs.Employee_Mngt_2.entity.Employee;
import com.cfs.Employee_Mngt_2.exception.ResourceNotFoundException;
import com.cfs.Employee_Mngt_2.repository.DepartmentRepository;
import com.cfs.Employee_Mngt_2.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Employee saveEmployee(Integer id, Employee employee) {
        Department department=departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Department not found with id = "+id));

        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee not found by Id "+id));
    }

    @Override
    public Employee updateEmployee(Integer id, Employee employee) {
        Employee existingEmployee=employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee not found by id "+id));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        if (employee.getDepartment()!=null && employee.getDepartment().getId()!=null)
        {
            Integer deptId=employee.getDepartment().getId();

            Department department=departmentRepository.findById(deptId)
                    .orElseThrow(()->new ResourceNotFoundException("Department not found with id = "+id));

            existingEmployee.setDepartment(department);
        }

        return employeeRepository.save(existingEmployee);

    }

    @Override
    public void deleteEmployee(Integer id) {
        Employee existingEmployee=employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee not found with id = "+id));

        employeeRepository.delete(existingEmployee);    }
}
