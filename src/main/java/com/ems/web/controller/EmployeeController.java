package com.ems.web.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.web.dto.DeveloperRequest;
import com.ems.web.dto.ManagerRequest;
import com.ems.web.model.Employee;
import com.ems.web.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping("/manager")
    public ResponseEntity<Employee> addManager(@Valid @RequestBody ManagerRequest request) {
        Employee saved = service.addManager(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/developer")
    public ResponseEntity<Employee> addDeveloper(@Valid @RequestBody DeveloperRequest request) {
        Employee saved = service.addDeveloper(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable int id) {
        service.delete(id);
        return Map.of("message", "Employee " + id + " deleted.");
    }
}