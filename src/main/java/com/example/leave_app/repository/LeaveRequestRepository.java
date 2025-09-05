package com.example.leave_app.repository;

import com.example.leave_app.entity.LeaveRequest;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository extends JpaRepository <LeaveRequest, Integer> {
}
