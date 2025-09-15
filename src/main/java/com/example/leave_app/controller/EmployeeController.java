package com.example.leave_app.controller;

import com.example.leave_app.dto.UserDto;
import com.example.leave_app.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @PostMapping
    public UserDto createEmployee(@RequestBody UserDto employeeDto) {
        return employeeService.createEmployee(employeeDto);
    }
    @GetMapping
    public List<UserDto> getAllEmployees() {

        return employeeService.getAllEmployees();
    }
    @GetMapping("/{id}")
    public UserDto getEmployeeById(@PathVariable Integer id) {

        return employeeService.getEmployeeById(id);
    }
    @PutMapping("/{id}")
    public UserDto updateEmployee(@PathVariable Integer id, @RequestBody UserDto employeeDto)
    {
        return employeeService.updateEmployee(id, employeeDto);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
