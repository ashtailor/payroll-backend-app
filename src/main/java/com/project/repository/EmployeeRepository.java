package com.project.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.auth.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>
{
	Optional<Employee> findById(Integer id);
	 List<Employee> findAll();
		
}
