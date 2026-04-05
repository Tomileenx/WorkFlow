package com.workflow.demo.candidateOffer;

import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.enumFolder.CandidateStatus;
import com.workflow.demo.enumFolder.MemoStatus;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRepo;
import com.workflow.demo.unit.Unit;
import com.workflow.demo.unit.UnitRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CandidateOfferService {
    private final CandidateOfferRepo candidateOfferRepo;
    private final CandidateOfferMapper candidateOfferMapper;
    private final DepartmentRepo departmentRepo;
    private final UnitRepo unitRepo;
    private final LevelRepo levelRepo;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public CandidateOfferResponse createOffer(CandidateOfferRequest request) {
        if (candidateOfferRepo.existsByCandidateNameAndDepartment_idAndUnit_idAndLevel_id(
                request.candidateName(),
                request.departmentId(),
                request.unitId(),
                request.levelId()
        )) {
            throw new AlreadyExists("Candidate offer already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        Unit unit = unitRepo.findById(request.unitId())
                .orElseThrow(() -> new NotFound(request.unitId() + " not found"));

        Level level = levelRepo.findById(request.levelId())
                .orElseThrow(() -> new NotFound(request.levelId() + " not found"));

        CandidateOffer offer = candidateOfferMapper.toEntity(request);
        offer.setDepartment(department);
        offer.setUnit(unit);
        offer.setLevel(level);
        offer.setStatus(CandidateStatus.PENDING);

        candidateOfferRepo.save(offer);

        return candidateOfferMapper.toResponse(offer);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public CandidateOfferResponse updateOffer(UUID id, CandidateOfferUpdateRequest request) {
        CandidateOffer offer = candidateOfferRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        if (!EnumSet.of(CandidateStatus.PENDING, CandidateStatus.ONBOARDED)
                .contains(offer.getStatus())
        ) {
            throw new IllegalArgumentException("Only pending and onboarded offers can be updated");
        }

        candidateOfferMapper.updateEntityFromRequest(request, offer);

        return candidateOfferMapper.toResponse(offer);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
   public void deleteOffer(UUID id) {
       CandidateOffer offer = candidateOfferRepo.findById(id)
               .orElseThrow(() -> new NotFound(id + " not found"));

       if (offer.getStatus() != CandidateStatus.REJECTED) {
           throw new IllegalArgumentException("Only rejected offers can be deleted");
       }

       candidateOfferRepo.delete(offer);
   }

   @PreAuthorize("hasRole('HUMAN_RESOURCE')")
   @Transactional
   public CandidateOfferResponse getOffer(UUID id) {
        CandidateOffer offer = candidateOfferRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        return candidateOfferMapper.toResponse(offer);
   }

   @PreAuthorize("hasRole('HUMAN_RESOURCE')")
   @Transactional
   public Page<CandidateOfferResponse> getAllOffers(
           CandidateStatus status,
           Pageable pageable
   ) {
        Page<CandidateOffer> page = candidateOfferRepo.findByStatus(status, pageable);

        return page.map(candidateOfferMapper::toResponse);
   }

}
