package com.example.leave_app.dto;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;


import java.util.Date;

@Entity
@Data
public class AdminDto {
    @Id

     private Integer id;
    @NotBlank(message = ("EmployeeName can not be empty"))
//    private String employeeName;
//    @NotBlank(message = ("LeaveType cannot be Blank"))
    private String leaveType;
    @FutureOrPresent(message = "Leave start date cannot be in the past")
    private Date startDate;
    @Future(message = "Leave End Date cannot be in the past ")
    private  Date endDate;
//    @NotNull(message = ("isPaid is required"))
//    private boolean isPaid;
    @NotNull(message = ("status is required"))
    @Pattern(regexp = "PENDING|APPROVED|REJECT",
             message = "status must be in PENDING,APPROVED OR REJECT")
    private String  status;

}
