package com.example.employee.employee_registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.employee_registration.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
