package com.example.leave_app.mapper;

import com.example.leave_app.dto.AdminDto;
import com.example.leave_app.entity.Admin;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.springframework.stereotype.Repository;

@Repository
@Mapper(componentModel = "spring")
public interface AdminMapper {

    AdminDto toDto(Admin entity);

    Admin toEntity(AdminDto dto);
}
