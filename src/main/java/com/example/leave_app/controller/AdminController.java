
package com.example.leave_app.controller;

import com.example.leave_app.dto.LeaveRequestDto;

import com.example.leave_app.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/leaves")
public class AdminController {


    private final AdminService managerService;

    @Autowired
    public AdminController(AdminService managerService) {
        this.managerService = managerService;
    }

    @GetMapping
    public List<LeaveRequestDto> getAllLeaves() {
        AdminController managerService = null;
        return managerService.getAllLeaves();
    }
    @PutMapping("/{id}/approve")
    public LeaveRequestDto approveLeave(@PathVariable Integer id) {
        return managerService.approveLeave(id);
    }


    @PutMapping("/{id}/reject")
    public LeaveRequestDto rejectLeave(@PathVariable Integer id) {
        return managerService.rejectLeave(id);
    }
}
