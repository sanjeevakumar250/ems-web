package com.ems.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class ManagerRequest extends EmployeeRequest {

    @PositiveOrZero(message = "Team size cannot be negative")
    private int teamSize;

    public int getTeamSize() { return teamSize; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }
}