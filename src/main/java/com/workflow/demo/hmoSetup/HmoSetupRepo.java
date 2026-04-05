package com.workflow.demo.hmoSetup;

import com.workflow.demo.eVoucherApproval.EVoucherApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HmoSetupRepo extends JpaRepository<HmoSetup, UUID> {
    boolean existsByUser_Id(UUID userId);
}
