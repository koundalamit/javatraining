package com.example.employee.service;

import com.example.employee.Employee;
import com.example.employee.EmployeeRepository;
import com.example.employee.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private EmployeeRepository repository;
    @Autowired
    private JwtUtil jwtUtil;

    public String authenticate(String username, String password) {
        Employee user = repository.findAll().stream()
                .filter(e -> username.equals(e.getUsername()) && password.equals(e.getPassword()))
                .findFirst().orElse(null);
        if (user != null) {
            return jwtUtil.generateToken(user.getUsername());
        }
        return null;
    }
}
