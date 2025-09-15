//package com.example.leave_app.controller;
//
//import com.example.leave_app.service.LeaveBalanceService;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/leavebalance")
//public class LeaveBalanceController {
//    private LeaveBalanceService leaveBalanceService;
//
//
//}
package com.example.leave_app.controller;

import com.example.leave_app.dto.LeaveBalanceDto;
import com.example.leave_app.service.LeaveBalanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/leave-balances")
public class LeaveBalanceController {

    private final LeaveBalanceService leaveBalanceService;

    public LeaveBalanceController(LeaveBalanceService leaveBalanceService) {
        this.leaveBalanceService = leaveBalanceService;
    }

    // ✅ Create / Save leave balance
    @PostMapping
    public ResponseEntity<LeaveBalanceDto> createLeaveBalance(@RequestBody LeaveBalanceDto dto) {
        LeaveBalanceDto saved = leaveBalanceService.save(dto);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get leave balances for an employee
    @GetMapping("/{empId}")
    public ResponseEntity<List<LeaveBalanceDto>> getBalances(@PathVariable Integer empId) {
        List<LeaveBalanceDto> balances = leaveBalanceService.getBalancesForEmployee(empId);
        return ResponseEntity.ok(balances);
    }

    // ✅ Update leave balance after leave taken
    @PutMapping("/{empId}")
    public ResponseEntity<String> updateBalance(
            @PathVariable Integer empId,
            @RequestParam String leaveType,
            @RequestParam int daysTaken) {

        leaveBalanceService.updateLeaveBalance(empId, leaveType, daysTaken);
        return ResponseEntity.ok("Leave balance updated successfully!");
    }
}

