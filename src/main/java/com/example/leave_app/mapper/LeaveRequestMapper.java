package com.example.leave_app.mapper;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.LeaveRequest;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Repository;

@Repository
@Mapper(componentModel = "spring")
public interface LeaveRequestMapper {

    LeaveRequestDto toDto(LeaveRequest entity);

    LeaveRequest toEntity(LeaveRequestDto dto);
}
