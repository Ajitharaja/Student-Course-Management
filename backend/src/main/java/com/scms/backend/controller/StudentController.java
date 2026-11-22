package com.scms.backend.controller;

import com.scms.backend.dto.LoginRequest;
import com.scms.backend.dto.RegisterRequest;
import com.scms.backend.model.Student;
import com.scms.backend.security.JwtUtil;
import com.scms.backend.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        Student student = new Student();
        student.setName(request.name().trim());
        student.setEmail(request.email().trim().toLowerCase());
        student.setDepartment(request.department().trim());
        student.setPassword(request.password());

        Student saved = studentService.registerStudent(student);
        return ResponseEntity.ok(Map.of(
                "id", saved.getId(),
                "name", saved.getName(),
                "email", saved.getEmail(),
                "department", saved.getDepartment()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Student student = studentService.loginStudent(
                request.email().trim().toLowerCase(),
                request.password()
        );

        String token = jwtUtil.generateToken(student.getEmail());

        return ResponseEntity.ok(Map.of(
                "token", token,
                "name", student.getName(),
                "email", student.getEmail(),
                "department", student.getDepartment()
        ));
    }
}