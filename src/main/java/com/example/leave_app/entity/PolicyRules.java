package com.example.leave_app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "policy_rules")

    public class PolicyRules {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "emp_id", nullable = false)
        private LeaveTypes leaveType;

        private boolean carryForward;

        @Column(name = "max_carry_forward")
        private int maxCarryForward;

        private int yearlyQuota;
    }


