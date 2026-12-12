package com.ems.web.model;

import java.time.LocalDate;
import java.time.Period;

public abstract class Employee implements Payable {

    public static final double TAX_RATE = 0.10;

    private int id;
    private String name;
    private double salary;
    private Department department;
    private String email;
    private String phone;
    private LocalDate joiningDate;

    public Employee(int id, String name, double salary, Department department,
                    String email, String phone, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.joiningDate = joiningDate;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDate getJoiningDate() { return joiningDate; }

    public int getYearsOfService() {
        return Period.between(joiningDate, LocalDate.now()).getYears();
    }

    public double getTotalSalary() {
        return calculateSalary();
    }

    public abstract double calculateSalary();

    @Override
    public double calculateTax() {
        return calculateSalary() * TAX_RATE;
    }
}