package com.example.leave_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@Table(name="leave-types")
public class LeaveTypes {
    @Id
    @Column(name="empId")
    private Long id;
    @Column(name="leaveType")
    private  String leaveType;
    @Column(name="description")
    private String description;
    @Column(name="isPaid")
    private boolean isPaid=true;


    public Object getName() {
        return null;
    }

    public Object getDescription() {
        return null;
    }

    public Object getMaxDays() {
        return null;
    }

    public void setName(Object name) {
    }

    public void setDescription(Object description) {
    }

    public void setMaxDays(Object maxDays) {
    }
}
