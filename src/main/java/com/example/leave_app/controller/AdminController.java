package com.example.leave_app.controller;

import com.example.leave_app.dto.AdminDto;
import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.Admin;
import com.example.leave_app.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/leaves")
public class AdminController {
     @Autowired(required = true)
    private AdminService adminService;
     @GetMapping
    public List<AdminDto> getAllLeaves() {
         return adminService.getAllLeaves();
    }

    @PutMapping("/admin/leaves/{id}/approve")
    public AdminDto approve(@PathVariable Integer id) {
        return adminService.approveLeave(id, true);
    }
    @PutMapping("/admin/leaves/{id}/reject")
    public AdminDto reject(@PathVariable Integer id) {
        return adminService.approveLeave(id, false);
    }

}
