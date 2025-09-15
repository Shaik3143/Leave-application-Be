package com.example.leave_app.mapper;

import com.example.leave_app.dto.UserDto;
import com.example.leave_app.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(Employee entity);
    @Mapping(source = "email",target = "email",ignore = false)
    @Mapping(source = "employeeName",target = "employeeName",ignore = false)
    Employee toEntity(UserDto dto);
}
