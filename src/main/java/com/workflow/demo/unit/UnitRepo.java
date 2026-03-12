package com.workflow.demo.unit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UnitRepo extends JpaRepository<Unit, UUID> {
    boolean existsByNameIgnoreCase(String name);
}
