package com.example.employee.service;

import com.example.employee.Employee;
import com.example.employee.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employee) {
        employee.setId(id);
        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    public Optional<Employee> getSecondHighestSalaryEmployee() {
        return repository.findSecondHighestSalaryEmployee();
    }

    public boolean isValidUser(String username) {
        return repository.findAll().stream().anyMatch(e -> e.getUsername().equals(username));
    }
}
