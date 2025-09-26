package com.example.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping
    public ResponseEntity<List<Employee>> getAll(HttpServletRequest request) {
        String token = extractToken(request);
        String username = jwtUtil.extractUsername(token);
        if (employeeService.isValidUser(username) && jwtUtil.validateToken(token, username)) {
            return ResponseEntity.ok(employeeService.getAllEmployees());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping
    public ResponseEntity<Employee> create(HttpServletRequest request, @RequestBody Employee employee) {
        String token = extractToken(request);
        String username = jwtUtil.extractUsername(token);
        if (employeeService.isValidUser(username) && jwtUtil.validateToken(token, username)) {
            return ResponseEntity.ok(employeeService.saveEmployee(employee));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(HttpServletRequest request, @PathVariable Long id, @RequestBody Employee employee) {
        String token = extractToken(request);
        String username = jwtUtil.extractUsername(token);
        if (employeeService.isValidUser(username) && jwtUtil.validateToken(token, username)) {
            return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(HttpServletRequest request, @PathVariable Long id) {
        String token = extractToken(request);
        String username = jwtUtil.extractUsername(token);
        if (employeeService.isValidUser(username) && jwtUtil.validateToken(token, username)) {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
    // Helper to extract token from Authorization header
    private String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }


    // Endpoint to fetch the second highest expected salary
    @GetMapping("/second-highest-salary")
    public ResponseEntity<Double> getSecondHighestSalary(HttpServletRequest request) {
        String token = extractToken(request);
        String username = jwtUtil.extractUsername(token);
        if (employeeService.isValidUser(username) && jwtUtil.validateToken(token, username)) {
            return employeeService.getSecondHighestSalaryEmployee()
                .map(e -> ResponseEntity.ok(e.getExpectedSalary()))
                .orElse(ResponseEntity.notFound().build());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
