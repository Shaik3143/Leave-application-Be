package com.example.leave_app.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

@Entity
@Data
@
        Table(name="Holidays")
public class Holidays {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "emp_id", nullable = false)
    private LeaveTypes leaveTypes;
    @NotNull
    private LocalDate HolidayDate;
    @NotNull
    private String Description;

}