package com.workflow.demo.eMemoApproval;

import com.workflow.demo.enumFolder.EmemoType;
import com.workflow.demo.level.Level;
import com.workflow.demo.user.User;
import jakarta.persistence.*;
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
@Table(uniqueConstraints = @UniqueConstraint(
        columnNames = {"ememo_type", "level_id"}
    )
)
public class EMemoApproval {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmemoType ememoType;

    @ManyToOne
    @JoinColumn(name = "officer_user_id")
    private User officer;

    public String getOfficerLabel() {
        return this.ememoType == EmemoType.GENERAL
                ? "APPROVAL"
                : "COMMITTEE";
    }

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
