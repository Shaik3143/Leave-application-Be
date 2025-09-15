package com.example.leave_app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Entity
@Data
@Table(name="Leave_Balance")
public class LeaveBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name="EmployeeId")
    private int employeeId;
    @Column(name = "EmployeeName")
    private String employeeName;
    @Column(name = "LeaveType")
    private String leaveType;
    @Column(name = "Total leaves")
    private int totalLeaves;
    @Column(name = "Used Leaves")
    private int usedLeaves;
    @Column(name = "Remaining Leaves")
    private int remainingLeaves;

}
