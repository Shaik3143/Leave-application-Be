package com.example.leave_app.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class LeaveBalanceDto {
    @Id
    @NotNull(message =(" id can not null"))
    @Min(0)
    private int id;
    @NotNull(message = ("emp_id cannot be empty"))

    private int emp_id;
    @Pattern(regexp = "//d+", message = ("employeeName cannot be blank"))

    private String employeeName;
    @Pattern(regexp = "//d+", message = ("leaveType cannot be blank"))
    private String leaveType;
    @Min(0)
    @Max(365)
    @NotNull(message = ("totalLeaves cannot be null "))
    private int totalLeaves;
    @Min(0)
    @NotNull(message = ("usedLeaves cannot be null "))
    private int usedLeaves;
    @Min(0)
    @NotNull(message = ("remainingLeaves cannot be null "))
    private int remainingLeaves;
}
