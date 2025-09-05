package com.example.leave_app.mapper;

import com.example.leave_app.dto.LeaveBalanceDto;
import com.example.leave_app.entity.LeaveBalance;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Repository;

@Repository
@Mapper(componentModel = "spring")
public interface LeaveBalanceMapper {

    LeaveBalanceDto toDto(LeaveBalance entity);
    LeaveBalance toEntity(LeaveBalanceDto dto);
}
