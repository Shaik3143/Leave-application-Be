package com.example.leave_app.controller;

import com.example.leave_app.entity.LeaveTypes;
import com.example.leave_app.service.LeaveTypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaveTypes")
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;

    public LeaveTypeController(LeaveTypeService leaveTypeService) {
        this.leaveTypeService = leaveTypeService;
    }

    @GetMapping
    public List<LeaveTypes> getAll() {
        return leaveTypeService.getAll();
    }

//    @GetMapping("/{id}")
//    public LeaveTypes getById(@PathVariable Long id) {
//        return leaveTypeService.getById(id);
//    }

    @PostMapping
    public LeaveTypes create(@RequestBody LeaveTypes leaveType) {
        return leaveTypeService.create(leaveType);
    }
//
//    @PutMapping("/{id}")
//    public LeaveTypes update(@PathVariable Long id, @RequestBody LeaveTypes updatedLeaveType) {
//        return leaveTypeService.update(id, updatedLeaveType);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        leaveTypeService.delete(id);
//    }
}
