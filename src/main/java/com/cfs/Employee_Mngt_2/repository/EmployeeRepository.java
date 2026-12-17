package com.cfs.Employee_Mngt_2.repository;

import com.cfs.Employee_Mngt_2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
