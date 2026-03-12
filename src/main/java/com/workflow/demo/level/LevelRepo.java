package com.workflow.demo.level;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LevelRepo extends JpaRepository<Level, UUID> {
    boolean existsByLevel(Integer level);
}
