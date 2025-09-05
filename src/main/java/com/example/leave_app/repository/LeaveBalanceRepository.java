package com.example.leave_app.repository;

import com.example.leave_app.entity.LeaveBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance,Integer> {

    List<LeaveBalance> findByEmployeeId(Integer empId);
}
