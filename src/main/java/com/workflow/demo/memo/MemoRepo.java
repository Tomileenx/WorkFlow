package com.workflow.demo.memo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MemoRepo extends JpaRepository<Memo, UUID> {
    boolean existsByMemoTitleIgnoreCase(String title);
}
