package com.example.leave_app.controller;

import com.example.leave_app.service.LeaveBalanceService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leavebalance")
public class LeaveBalanceController {
    private LeaveBalanceService leaveBalanceService;


}
