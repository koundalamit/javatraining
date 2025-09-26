package com.example.employee.repository;

import com.example.employee.model.Employee;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

/**
 * Repository interface for Employee entity.
 * Extends JpaRepository to provide CRUD operations.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	/**
	 * Finds the employee with the second highest expected salary.
	 * Uses native SQL query with LIMIT and OFFSET.
	 * @return Optional<Employee> with the second highest salary
	 */
	@Query(value = "SELECT * FROM Employee ORDER BY expected_salary DESC LIMIT 1 OFFSET 1", nativeQuery = true)
	Optional<Employee> findSecondHighestSalaryEmployee();
}
}
