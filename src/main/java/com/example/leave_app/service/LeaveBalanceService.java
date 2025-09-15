package com.example.leave_app.service;

import com.example.leave_app.dto.LeaveBalanceDto;
import com.example.leave_app.entity.LeaveBalance;
import com.example.leave_app.mapper.LeaveBalanceMapper;
import com.example.leave_app.repository.LeaveBalanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveBalanceService {
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final LeaveBalanceMapper leaveBalanceMapper;

    public LeaveBalanceService(LeaveBalanceRepository leaveBalanceRepository, LeaveBalanceMapper leaveBalanceMapper) {
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.leaveBalanceMapper = leaveBalanceMapper;
    }

    public LeaveBalanceDto save(LeaveBalanceDto dto){
        LeaveBalance entity = leaveBalanceMapper.toEntity(dto);
        LeaveBalance saved = leaveBalanceRepository.save(entity);
        return leaveBalanceMapper.toDto(saved);
    }

    public List<LeaveBalanceDto> getBalancesForEmployee(Integer empId) {
        return leaveBalanceRepository.findByEmployeeId(empId)
                .stream()
                .map(leaveBalanceMapper::toDto)
                .collect(Collectors.toList());
    }

    public void updateLeaveBalance(Integer empId, String leaveType, int daysTaken) {
        LeaveBalance balance = leaveBalanceRepository.findByEmployeeId(empId)
                .stream()
                .filter(b -> b.getLeaveType().equalsIgnoreCase(leaveType))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Leave type " + leaveType + " not found for employee " + empId));

        if (balance.getUsedLeaves() + daysTaken > balance.getTotalLeaves()) {
            throw new RuntimeException("Insufficient leave balance for " + leaveType);
        }

        balance.setUsedLeaves(balance.getUsedLeaves() + daysTaken);
        balance.setRemainingLeaves(balance.getTotalLeaves() - balance.getUsedLeaves());

        leaveBalanceRepository.save(balance);
    }
}



