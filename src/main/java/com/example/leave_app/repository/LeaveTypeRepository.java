package com.example.leave_app.repository;

import com.example.leave_app.entity.LeaveTypes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveTypeRepository extends JpaRepository <LeaveTypes, Long> {

}
