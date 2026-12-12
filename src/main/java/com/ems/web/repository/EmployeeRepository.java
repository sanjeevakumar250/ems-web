package com.ems.web.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ems.web.model.Department;
import com.ems.web.model.Developer;
import com.ems.web.model.Employee;
import com.ems.web.model.Manager;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Employee> findAll() {
        return jdbcTemplate.query("SELECT * FROM employees", this::mapRow);
    }
    public Employee findById(int id) {
        List<Employee> list = jdbcTemplate.query(
                "SELECT * FROM employees WHERE id = ?", this::mapRow, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public void insertManager(Manager m) {
        jdbcTemplate.update(
                "INSERT INTO employees (id, emp_type, name, salary, department, email, phone, "
                + "joining_date, team_size, language, overtime_hours) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                m.getId(), "MANAGER", m.getName(), m.getSalary(), m.getDepartment().name(),
                m.getEmail(), m.getPhone(), java.sql.Date.valueOf(m.getJoiningDate()),
                m.getTeamSize(), null, null);
    }

    public void insertDeveloper(Developer d) {
        jdbcTemplate.update(
                "INSERT INTO employees (id, emp_type, name, salary, department, email, phone, "
                + "joining_date, team_size, language, overtime_hours) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                d.getId(), "DEVELOPER", d.getName(), d.getSalary(), d.getDepartment().name(),
                d.getEmail(), d.getPhone(), java.sql.Date.valueOf(d.getJoiningDate()),
                null, d.getLanguage(), d.getOvertimeHours());
    }

    public boolean deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM employees WHERE id = ?", id) > 0;
    }

    private Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        double salary = rs.getDouble("salary");
        Department dept = Department.valueOf(rs.getString("department"));
        String email = rs.getString("email");
        String phone = rs.getString("phone");
        LocalDate date = rs.getDate("joining_date").toLocalDate();

        if (rs.getString("emp_type").equals("MANAGER")) {
            return new Manager(id, name, salary, dept, email, phone, date,
                    rs.getInt("team_size"));
        } else {
            return new Developer(id, name, salary, email, phone, date,
                    rs.getString("language"), rs.getInt("overtime_hours"));
        }
    }
}