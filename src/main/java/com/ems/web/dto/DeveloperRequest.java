package com.ems.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class DeveloperRequest extends EmployeeRequest {

    @NotBlank(message = "Programming language is required")
    private String language;

    @PositiveOrZero(message = "Overtime hours cannot be negative")
    private int overtimeHours;

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public int getOvertimeHours() { return overtimeHours; }
    public void setOvertimeHours(int overtimeHours) { this.overtimeHours = overtimeHours; }
}