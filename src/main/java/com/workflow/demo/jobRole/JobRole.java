package com.workflow.demo.jobRole;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.workflow.demo.department.Department;
import com.workflow.demo.enumFolder.CandidateStatus;
import com.workflow.demo.level.Level;
import com.workflow.demo.unit.Unit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class JobRole {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(unique = true)
    private String jobRole;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "unit_id")
    private Unit unit;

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
