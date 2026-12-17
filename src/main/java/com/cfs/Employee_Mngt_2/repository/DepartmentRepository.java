package com.cfs.Employee_Mngt_2.repository;

import com.cfs.Employee_Mngt_2.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {

}
