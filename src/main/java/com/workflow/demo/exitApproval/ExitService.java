package com.workflow.demo.exitApproval;

import com.workflow.demo.designation.Designation;
import com.workflow.demo.designation.DesignationRepo;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.staffExitApproval.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class ExitService {
    private final ExitRepo exitRepo;
    private final DesignationRepo designRepo;
    private final ExitMapper exitMapper;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public ExitResponse createExit(ExitRequest request) {
        if (exitRepo.existsByDesignation_IdAndApprovalLevelAndApprovingDesignation(
                request.designationId(),
                request.approvalLevel(),
                request.approvingDesignation())
        )
        {
            throw new AlreadyExists(
                    "Exit approval already exists"
            );
        }

        Designation design = designRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        ExitApproval exit = exitMapper.toEntity(request);
        exit.setDesignation(design);

        exitRepo.save(exit);

        return exitMapper.toResponse(exit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public ExitResponse updateExit(UUID id, ExitRequest request) {
        ExitApproval exit = exitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        if (exitRepo.existsByDesignation_IdAndApprovalLevelAndApprovingDesignationAndIdNot(
                request.designationId(),
                request.approvalLevel(),
                request.approvingDesignation(),
                id
        )) {
            throw new AlreadyExists("Exit approval already exists");
        }

        Designation design = designRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        exitMapper.updateEntityFromRequest(request, exit);
        exit.setDesignation(design);

        exitRepo.save(exit);

        return exitMapper.toResponse(exit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteExit(UUID id) {
        ExitApproval exit = exitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        exitRepo.delete(exit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public ExitResponse getExit(UUID id) {
        ExitApproval exit = exitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

       return exitMapper.toResponse(exit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<ExitResponse> getAllExit(Pageable pageable) {
        if (pageable.getPageSize() > 20) {
            pageable = PageRequest.of(pageable.getPageNumber(), 20, pageable.getSort());
        }

        Page<ExitApproval> page = exitRepo.findAll(pageable);

        return page.map(exitMapper::toResponse);
    }
}
