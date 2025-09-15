
package com.example.leave_app.service;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.LeaveRequest;
import com.example.leave_app.mapper.AdminMapper;
import com.example.leave_app.mapper.LeaveRequestMapper;
import com.example.leave_app.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveRequestMapper leaveRequestMapper;
    private final AdminMapper adminMapper;

    @Autowired
    public AdminService(LeaveRequestRepository leaveRequestRepository,
                        LeaveRequestMapper leaveRequestMapper, AdminMapper adminMapper) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveRequestMapper = leaveRequestMapper;
        this.adminMapper = adminMapper;
    }

    public LeaveRequestDto approveLeave(Integer leaveId) {
        return updateStatus(leaveId, "APPROVED");
    }
    public LeaveRequestDto rejectLeave(Integer leaveId) {
        return updateStatus(leaveId, "REJECT");
    }
    private LeaveRequestDto updateStatus(Integer leaveId, String status) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(status);
        LeaveRequest updated = leaveRequestRepository.save(leave);
        return leaveRequestMapper.toDto(updated);
    }
    public List<LeaveRequestDto> getAllLeaves() {
        return leaveRequestRepository.findAll()
                .stream()
                .map(leaveRequestMapper::toDto)
                .collect(Collectors.toList());
    }
}

