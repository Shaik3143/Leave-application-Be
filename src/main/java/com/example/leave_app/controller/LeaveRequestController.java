//package com.example.leave_app.controller;
//
//import com.example.leave_app.dto.LeaveRequestDto;
//import com.example.leave_app.entity.LeaveRequest;
//import com.example.leave_app.service.LeaveRequestService;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//
//@RequestMapping("/api/leaves")
//public class LeaveRequestController {
//    @Autowired(required = true)
//    private LeaveRequestService leaveRequestService;
//@PostMapping
//    public  ResponseEntity <LeaveRequestDto> createLeave(@RequestBody @Valid LeaveRequestDto dto, LeaveRequest entity){
//
//    return ResponseEntity.ok(leaveRequestService.save(dto,entity));
//    }
//    @GetMapping("/{id}")
//    public ResponseEntity<LeaveRequestDto>GetById(@PathVariable Integer id){
//    return ResponseEntity.ok(leaveRequestService.getLeave(id));
//    }
//    @GetMapping
//    public List<LeaveRequestDto> getAllLeaves(){
//            return leaveRequestService.getAllLeaves();
//    }
//}

package com.example.leave_app.controller;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.service.LeaveRequestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @PostMapping
    public ResponseEntity<LeaveRequestDto> createLeave(@Valid @RequestBody LeaveRequestDto dto) {
        return ResponseEntity.ok(leaveRequestService.createLeaveRequest(dto));
    }

    @GetMapping
    public ResponseEntity<List<LeaveRequestDto>> getAll() {
        return ResponseEntity.ok(leaveRequestService.getAllRequests());
    }
    @GetMapping("/{id}")
    public ResponseEntity<LeaveRequestDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(leaveRequestService.getRequestById(id));
    }



@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteLeave(@PathVariable Integer id) {
    leaveRequestService.deleteLeaveRequest(id);
    return ResponseEntity.noContent().build();
}

}

