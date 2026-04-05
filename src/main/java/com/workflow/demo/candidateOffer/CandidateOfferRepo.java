package com.workflow.demo.candidateOffer;

import com.workflow.demo.enumFolder.CandidateStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CandidateOfferRepo extends JpaRepository<CandidateOffer, UUID> {
    boolean existsByCandidateNameAndDepartment_idAndUnit_idAndLevel_id(
            String candidateName,
            UUID departmentId,
            UUID unitId,
            UUID levelId
    );

    Page<CandidateOffer> findByStatus(CandidateStatus status, Pageable pageable);
}
