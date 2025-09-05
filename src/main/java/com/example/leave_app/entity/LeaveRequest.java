package com.example.leave_app.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name="LeaveRequests")
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(name="EmployeeName")
    private String employeeName;
    @Column (name = "LeaveType")
    private String leaveType;
    @Column(name="Reason")
    private String Reason;
    @Column(name="Start Date")
    private Date startDate;
    @Column(name="End Date")
    private Date endDate;
//    @Column(name="Paid")
//    private boolean isPaid;
//
//    @Column(name="Status",columnDefinition = "default 'Pending'")
//    private String status="Pending";
}
