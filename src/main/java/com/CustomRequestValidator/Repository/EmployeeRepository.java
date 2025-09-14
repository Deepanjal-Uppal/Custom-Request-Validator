package com.CustomRequestValidator.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CustomRequestValidator.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
