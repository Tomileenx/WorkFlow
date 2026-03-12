package com.workflow.demo.eMemoApproval;

import com.workflow.demo.enumFolder.EmemoType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EMemoApprovalRepo extends JpaRepository<EMemoApproval, UUID> {
    boolean existsByEmemoTypeAndLevel_Id(EmemoType eMemoType, UUID levelId);

    boolean existsByEmemoTypeAndLevel_IdAndIdNot(
            EmemoType ememoType,
            UUID levelId,
            UUID memoId
    );
}
