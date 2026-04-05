package com.workflow.demo.candidateOffer;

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
@Table(
     name = "candidate_offer",
     uniqueConstraints = {
           @UniqueConstraint(
                name = "uk_candidate_offer",
                columnNames = {"candidate_name", "department_id", "unit_id", "level_id"}
           )
     }
)
public class CandidateOffer {
    @Id
    @GeneratedValue
    private UUID id;

    private String candidateName;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "unit_id")
    private Unit unit;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate proposedStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate newStartDate;

    private String officialEmail;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Enumerated(EnumType.STRING)
    private CandidateStatus status = CandidateStatus.PENDING;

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
