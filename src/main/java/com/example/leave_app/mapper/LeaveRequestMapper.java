
package com.example.leave_app.mapper;

import com.example.leave_app.dto.LeaveRequestDto;
import com.example.leave_app.entity.Employee;
import com.example.leave_app.entity.LeaveRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface LeaveRequestMapper {

    LeaveRequest toEntity(LeaveRequestDto dto);

    LeaveRequestDto toDto(LeaveRequest entity);

//    @Named("idToEmployee")
//    default Employee mapIdToEmployee(Integer id) {
//        if (id == null) return null;
//        Employee e = new Employee();
//        e.setId(id);
//        return e;
//    }
}

