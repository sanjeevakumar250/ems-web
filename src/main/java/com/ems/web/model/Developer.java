package com.ems.web.model;

import java.time.LocalDate;

public class Developer extends Employee {

    private String language;
    private int overtimeHours;

    public Developer(int id, String name, double salary,
                     String email, String phone, LocalDate joiningDate,
                     String language, int overtimeHours) {
        super(id, name, salary, Department.IT, email, phone, joiningDate);
        this.language = language;
        this.overtimeHours = overtimeHours;
    }

    public String getLanguage() { return language; }
    public int getOvertimeHours() { return overtimeHours; }

    @Override
    public double calculateSalary() {
        return getSalary() + (overtimeHours * 500);
    }
}