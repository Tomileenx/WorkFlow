package com.workflow.demo.hmoApplication;

import com.workflow.demo.hmo.Hmo;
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
public class HmoApplication {
    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "hmo_id")
    private Hmo hmo;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String hmoFormPath;

    private String bucket;

    private String originalFileName;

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
