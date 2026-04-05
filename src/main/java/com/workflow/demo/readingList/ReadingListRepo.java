package com.workflow.demo.readingList;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReadingListRepo extends JpaRepository<ReadingList, UUID> {
    boolean existsByOriginalFileName(String originalFileName);
}
