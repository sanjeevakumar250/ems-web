package com.ems.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.web.dto.DeveloperRequest;
import com.ems.web.dto.ManagerRequest;
import com.ems.web.exception.DuplicateEmployeeException;
import com.ems.web.exception.EmployeeNotFoundException;
import com.ems.web.model.Developer;
import com.ems.web.model.Employee;
import com.ems.web.model.Manager;
import com.ems.web.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee getById(int id) {
        Employee e = repository.findById(id);
        if (e == null) {
            throw new EmployeeNotFoundException(id);
        }
        return e;
    }

    public Employee addManager(ManagerRequest r) {
        if (repository.findById(r.getId()) != null) {
            throw new DuplicateEmployeeException(r.getId());
        }
        if (r.getDepartment() == null) {
            throw new IllegalArgumentException("Department is required for a Manager");
        }
        Manager m = new Manager(r.getId(), r.getName(), r.getSalary(), r.getDepartment(),
                r.getEmail(), r.getPhone(), r.getJoiningDate(), r.getTeamSize());
        repository.insertManager(m);
        return m;
    }

    public Employee addDeveloper(DeveloperRequest r) {
        if (repository.findById(r.getId()) != null) {
            throw new DuplicateEmployeeException(r.getId());
        }
        Developer d = new Developer(r.getId(), r.getName(), r.getSalary(),
                r.getEmail(), r.getPhone(), r.getJoiningDate(),
                r.getLanguage(), r.getOvertimeHours());
        repository.insertDeveloper(d);
        return d;
    }

    public void delete(int id) {
        if (!repository.deleteById(id)) {
            throw new EmployeeNotFoundException(id);
        }
    }
}