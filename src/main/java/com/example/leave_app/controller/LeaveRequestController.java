package com.example.leave_app.controller;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/leaves")
public class LeaveRequestController {
    @Autowired(required = true)
    private LeaveRequestService leaveRequestService;
@PostMapping
    public  ResponseEntity <LeaveRequestDto> createLeave(@RequestBody LeaveRequestDto dto){

    return ResponseEntity.ok(leaveRequestService.save(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<LeaveRequestDto>GetById(@PathVariable Integer id){
    return ResponseEntity.ok(leaveRequestService.getLeave(id));
    }
    @GetMapping
    public List<LeaveRequestDto> getAllLeaves(){
            return leaveRequestService.getAllLeaves();
    }
}
