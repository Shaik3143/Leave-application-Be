package com.example.leave_app.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="adminPanel")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
//    @Column (name="EmpolyeeName")
//    private String employeeName;
    @Column(name="LeaveType")
    private String leaveType;
    @Column(name="Start Date")
    private Date startDate;
    @Column (name="End Date")
    private Date endDate;
//    @Column(name="IsPaid")
//    private boolean isPaid;
    @Column (name="Status", nullable = false)
    private String status;

}
