package com.ems.web.model;

import java.time.LocalDate;

public class Manager extends Employee {

    private int teamSize;

    public Manager(int id, String name, double salary, Department department,
                   String email, String phone, LocalDate joiningDate, int teamSize) {
        super(id, name, salary, department, email, phone, joiningDate);
        this.teamSize = teamSize;
    }

    public int getTeamSize() { return teamSize; }

    @Override
    public double calculateSalary() {
        return getSalary() + (teamSize * 2000);
    }
}