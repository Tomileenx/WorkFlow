package com.workflow.demo.memo;


import com.workflow.demo.department.Department;
import com.workflow.demo.document.Document;
import com.workflow.demo.enumFolder.MemoStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Memo {
    @Id
    @GeneratedValue
    private UUID id;

    private String memoTitle;

    private String memoSubject;

    private String memoCode;

    @Column(columnDefinition = "TEXT")
    private String memoNotes;

    private Long amount;

    private String amountWords;

    private String beneficiary;

    @Enumerated(EnumType.STRING)
    private MemoStatus status = MemoStatus.DRAFT;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(
            mappedBy = "memo",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Document> documents = new HashSet<>();

    public void addDocument(Document document) {
        documents.add(document);
        document.setMemo(this);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
        document.setMemo(null);
    }

    @CreationTimestamp
    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(
            name = "updated_at",
            nullable = false
    )
    private LocalDateTime updatedAt;
}
