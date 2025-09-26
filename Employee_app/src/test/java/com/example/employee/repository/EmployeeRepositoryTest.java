package com.example.employee.repository;

import com.example.employee.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepositoryTest {
    @Autowired
    private EmployeeRepository repository;

    /**
     * Test saving and retrieving an employee
     */
    @Test
    void testSaveAndFindEmployee() {
        Employee emp = new Employee();
        emp.setUsername("user1");
        emp.setPassword("pass1");
        emp.setExpectedSalary(50000.0);
        emp.setName("Test User");
        emp.setRole("Developer");
        repository.save(emp);
        List<Employee> employees = repository.findAll();
        assertFalse(employees.isEmpty());
        assertEquals("user1", employees.get(0).getUsername());
    }

    /**
     * Test finding the second highest salary employee
     */
    @Test
    void testFindSecondHighestSalaryEmployee() {
        Employee emp1 = new Employee();
        emp1.setUsername("user1");
        emp1.setPassword("pass1");
        emp1.setExpectedSalary(60000.0);
        emp1.setName("User One");
        emp1.setRole("Developer");
        repository.save(emp1);

        Employee emp2 = new Employee();
        emp2.setUsername("user2");
        emp2.setPassword("pass2");
        emp2.setExpectedSalary(70000.0);
        emp2.setName("User Two");
        emp2.setRole("Manager");
        repository.save(emp2);

        Employee emp3 = new Employee();
        emp3.setUsername("user3");
        emp3.setPassword("pass3");
        emp3.setExpectedSalary(80000.0);
        emp3.setName("User Three");
        emp3.setRole("Lead");
        repository.save(emp3);

        Optional<Employee> secondHighest = repository.findSecondHighestSalaryEmployee();
        assertTrue(secondHighest.isPresent());
        assertEquals(70000.0, secondHighest.get().getExpectedSalary());
    }
}
