package com.workflow.demo.leaveType;

import com.workflow.demo.level.Level;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LeaveTypeRepo extends JpaRepository<LeaveType, UUID> {
    boolean existsByName(String name);
}
