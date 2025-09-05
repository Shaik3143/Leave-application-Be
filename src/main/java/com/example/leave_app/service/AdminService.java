package com.example.leave_app.service;

import com.example.leave_app.dto.AdminDto;
import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.Admin;
import com.example.leave_app.entity.LeaveRequest;
import com.example.leave_app.mapper.AdminMapper;
import com.example.leave_app.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {
    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;

    @Autowired(required = true)
    public AdminService(AdminRepository adminRepository, AdminMapper adminMapper) {
        this.adminRepository = adminRepository;
        this.adminMapper = adminMapper;
    }

    public AdminDto save(AdminDto dto) {
        Admin entity = adminMapper.toEntity(dto);
        Admin saved = adminRepository.save(entity);
        return adminMapper.toDto(saved);
    }
    public List<AdminDto> getAllLeaves(){
             return  adminRepository.findAll()
                     .stream()
                .map(adminMapper::toDto)
                .collect(Collectors.toList());
    }


    public AdminDto approveLeave(Integer id, boolean approve) {
          return adminRepository.findById(id)
                  .map(adminMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
    }
}
