package com.example.leave_app.service;

import com.example.leave_app.entity.LeaveTypes;
import com.example.leave_app.repository.LeaveTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;
@Autowired
    public LeaveTypeService(LeaveTypeRepository leaveTypeRepository) {
        this.leaveTypeRepository = leaveTypeRepository;
    }
    public LeaveTypes getById(Long id) {
        return leaveTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave type not found with id: " + id));
    }
    public List<LeaveTypes> getAll() {
        return leaveTypeRepository.findAll();
    }

//    public LeaveTypes update(Long id, LeaveTypes updatedLeaveType) {
//        LeaveTypes existing = leaveTypeRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Leave type not found with id: " + id));
//
//
//        existing.setName(updatedLeaveType.getName());
//        existing.setDescription(updatedLeaveType.getDescription());
//        existing.setMaxDays(updatedLeaveType.getMaxDays());
//
//        return leaveTypeRepository.save(existing);
//    }

    public LeaveTypes createUser(LeaveTypes user) {

    return user;
    }

//    public void delete(Long id) {
//    }

    public LeaveTypes create(LeaveTypes leaveType) {

    return leaveType;
    }
}

