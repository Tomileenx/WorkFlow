package com.workflow.demo.jobRole;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRoleRepo extends JpaRepository<JobRole, UUID> {
    boolean existsByJobRole(String jobRole);
}
