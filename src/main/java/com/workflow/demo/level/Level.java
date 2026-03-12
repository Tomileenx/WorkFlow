package com.workflow.demo.level;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Level {
    @Id
    @GeneratedValue
    private UUID id;

    private Integer level;

    private String code;

    private Long basicSalary;

    private int annualLeaveDays;

    private Long transportAllowance;

    private int totalLeaveDays;

    private int minimumLeaveDays;

    private Long domesticAllowance;

    private Long utilityAllowance;

    private int leaveExpirationInterval;

    private int lunchSubsidy;

    @CreationTimestamp
    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private Instant createdAt;

    @UpdateTimestamp
    @Column(
            name = "updated_at",
            nullable = false
    )
    private Instant updatedAt;

}
