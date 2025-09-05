package com.example.leave_app.repository;

import com.example.leave_app.dto.AdminDto;
import com.example.leave_app.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminRepository extends JpaRepository <Admin,Integer> {

}
