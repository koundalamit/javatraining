package com.example.employee;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import java.util.Arrays;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeControllerTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeController controller;

    public EmployeeControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllAuthorized() {
        Employee emp = new Employee();
        emp.setUsername("user");
        emp.setPassword("pass");
        when(repository.findAll()).thenReturn(Arrays.asList(emp));
        ResponseEntity<?> response = controller.getAll("user", "pass");
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testGetAllUnauthorized() {
        when(repository.findAll()).thenReturn(Arrays.asList());
        ResponseEntity<?> response = controller.getAll("bad", "bad");
        assertEquals(401, response.getStatusCodeValue());
    }

    @Test
    void testCreateAuthorized() {
        Employee emp = new Employee();
        emp.setUsername("user");
        emp.setPassword("pass");
        when(repository.findAll()).thenReturn(Arrays.asList(emp));
        when(repository.save(any(Employee.class))).thenReturn(emp);
        ResponseEntity<?> response = controller.create("user", "pass", emp);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testUpdateAuthorized() {
        Employee emp = new Employee();
        emp.setUsername("user");
        emp.setPassword("pass");
        when(repository.findAll()).thenReturn(Arrays.asList(emp));
        when(repository.save(any(Employee.class))).thenReturn(emp);
        ResponseEntity<?> response = controller.update("user", "pass", 1L, emp);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testDeleteAuthorized() {
        Employee emp = new Employee();
        emp.setUsername("user");
        emp.setPassword("pass");
        when(repository.findAll()).thenReturn(Arrays.asList(emp));
        doNothing().when(repository).deleteById(anyLong());
        ResponseEntity<?> response = controller.delete("user", "pass", 1L);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testSecondHighestSalary() {
        Employee emp = new Employee();
        emp.setUsername("user");
        emp.setPassword("pass");
        emp.setExpectedSalary(50000.0);
        when(repository.findAll()).thenReturn(Arrays.asList(emp));
        when(repository.findSecondHighestSalaryEmployee()).thenReturn(Optional.of(emp));
        ResponseEntity<?> response = controller.getSecondHighestSalary("user", "pass");
        assertEquals(200, response.getStatusCodeValue());
    }
}
