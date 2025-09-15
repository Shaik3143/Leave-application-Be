
package com.example.leave_app.service;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.LeaveRequest;
import com.example.leave_app.mapper.LeaveRequestMapper;
import com.example.leave_app.repository.LeaveRequestRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveRequestMapper leaveRequestMapper;

    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository,
                               LeaveRequestMapper leaveRequestMapper) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveRequestMapper = leaveRequestMapper;
    }
    public LeaveRequestDto createLeaveRequest(@Valid LeaveRequestDto dto) {
        LeaveRequest entity = leaveRequestMapper.toEntity(dto);

        LeaveRequest saved = leaveRequestRepository.save(entity);
        return leaveRequestMapper.toDto(saved);
    }
    public List<LeaveRequestDto> getAllRequests() {
        return leaveRequestRepository.findAll()
                .stream()
                .map(leaveRequestMapper::toDto)
                .collect(Collectors.toList());
    }

    public LeaveRequestDto getRequestById(Integer id) {
        return leaveRequestRepository.findById(id)
                .map(leaveRequestMapper::toDto)
                .orElseThrow(() -> new RuntimeException("LeaveRequest not found with id " + id));
    }

//    // ✅ Update request status (Approve/Reject)
//    public LeaveRequestDto updateStatus(Integer id, String status) {
//        LeaveRequest leaveRequest = leaveRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("LeaveRequest not found with id " + id));
//
//        leaveRequest.setStatus(status.toUpperCase());
//        LeaveRequest updated = leaveRequestRepository.save(leaveRequest);
//
//        return leaveRequestMapper.toDto(updated);
//    }
public void deleteLeaveRequest(Integer id) {
    leaveRequestRepository.deleteById(id);
}
}

