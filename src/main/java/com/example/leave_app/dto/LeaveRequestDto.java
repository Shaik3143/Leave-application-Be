package com.example.leave_app.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class LeaveRequestDto {
    @Id
    private Integer id;
    @NotBlank(message = ("employeeName cannot be blank"))
    private String employeeName;
    @NotBlank(message = ("leaveType can not be blank"))
    private String leaveType;
    @NotNull(message = (" reason can not empty"))
    private String reason;
    @FutureOrPresent(message = ("start date cannot be in past"))
    private Date startDate;
    @Future(message = ("end date cannot be in past"))
    private  Date endDate;
//    @NotNull(message = ("isPaid is required"))
//    private  boolean isPaid;
//    @NotNull(message = ("status is required"))
//    private String status;

}
