package com.example.leave_app.mapper;

import com.example.leave_app.dto.AdminDto;
import com.example.leave_app.entity.Admin;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdminMapper {

    AdminDto toDto(Admin entity);
    Admin  toEntity(AdminDto dto);

}
