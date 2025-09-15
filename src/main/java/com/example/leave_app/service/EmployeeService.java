package com.example.leave_app.service;

import com.example.leave_app.dto.UserDto;
import com.example.leave_app.entity.Employee;
import com.example.leave_app.mapper.UserMapper;
import com.example.leave_app.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserMapper employeeMapper;

    public UserDto createEmployee(UserDto dto) {
        Employee entity = employeeMapper.toEntity(dto);
        Employee saved = employeeRepository.save(entity);
        return employeeMapper.toDto(saved);
    }
    public List<UserDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDto)
                .collect(Collectors.toList());
    }
    public UserDto getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    public UserDto updateEmployee(Integer id, UserDto dto) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setEmployeeName(dto.getEmployeeName());
        existing.setEmail(dto.getEmail());
        existing.setRole(dto.getRole());
        existing.setPassword(dto.getPassword());

        Employee updated = employeeRepository.save(existing);
        return employeeMapper.toDto(updated);
    }
    public void deleteEmployee(Integer id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }
}
