package com.workflow.demo.designation;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DesignationRepo extends JpaRepository<Designation, UUID>{
    boolean existsByNameIgnoreCase(String name);
}
