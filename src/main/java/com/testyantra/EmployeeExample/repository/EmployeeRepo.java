package com.testyantra.EmployeeExample.repository;

import com.testyantra.EmployeeExample.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

        public List<Employee>  findByName(String name);

        public List<Employee>  findByDepartment(String department);
}
