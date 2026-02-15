package com.example.emp_m_s.backend.repository;

import com.example.emp_m_s.backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{

}
