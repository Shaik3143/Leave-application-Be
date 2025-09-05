package com.example.leave_app.service;


import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.LeaveRequest;
import com.example.leave_app.mapper.LeaveRequestMapper;
import com.example.leave_app.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveRequestMapper leaveRequestMapper;

   @Autowired(required = true)
    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository, LeaveRequestMapper leaveRequestMapper) {
        this.leaveRequestRepository = leaveRequestRepository;
       this.leaveRequestMapper = leaveRequestMapper;
   }
   public LeaveRequestDto save(LeaveRequestDto dto){
       LeaveRequest entity=leaveRequestMapper.toEntity(dto);
       LeaveRequest saved=leaveRequestRepository.save(entity);
       return leaveRequestMapper.toDto(saved);
   }
    public LeaveRequestDto getLeave(Integer id) {
        return leaveRequestRepository.findById(id)
                .map(leaveRequestMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
    }

    public List<LeaveRequestDto> getAllLeaves() {

       return leaveRequestRepository.findAll()
               .stream()
               .map(leaveRequestMapper::toDto)
               .collect(Collectors.toList());

    }


}
