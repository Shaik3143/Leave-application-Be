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
        LeaveBalance entity=leaveBalanceMapper.toEntity(dto);
        LeaveBalance saved=leaveBalanceRepository.save(entity);
        return leaveBalanceMapper.toDto(saved);
    }
    public List<LeaveBalance> getBalancesForEmployee(Integer emp_id) {
        return leaveBalanceRepository.findByEmployeeId(emp_id);
    }

    public void updateLeaveBalance(Integer emp_id, String leaveType, int daysTaken) {
        LeaveBalance balance = leaveBalanceRepository.findByEmployeeId(emp_id)
                .stream()
                .filter(b -> b.getLeaveType().equals(leaveType))
                .findFirst()
                .orElseThrow();
        balance.setUsedLeaves(balance.getUsedLeaves() + daysTaken);
        balance.setRemainingLeaves(balance.getTotalLeaves() - balance.getUsedLeaves());
        leaveBalanceRepository.save(balance);
    }

}
