package com.workflow.demo.eMemoApproval;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.leaveApproval.LeaveApproval;
import com.workflow.demo.leaveApproval.LeaveApprovalResponse;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRepo;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class EMemoApprovalService {
    private final EMemoApprovalRepo eMemoApprovalRepo;
    private final LevelRepo levelRepo;
    private final UserRepo userRepo;
    private final EMemoApprovalMapper eMemoApprovalMapper;

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public EmemoApprovalResponse createEMemoApproval(EMemoApprovalRequest request) {
        if (eMemoApprovalRepo.existsByEmemoTypeAndLevel_Id(
                request.ememoType(),
                request.levelId()))
        {
            throw new AlreadyExists(
                    "Approval level already exists for this ememo type"
            );
        }

        Level level = levelRepo.findById(request.levelId())
                .orElseThrow(() -> new NotFound(request.levelId() + " not found"));

        User officer = userRepo.findById(request.officerId())
                .orElseThrow(() -> new NotFound(request.officerId() + " not found"));

        EMemoApproval eMemoApproval = eMemoApprovalMapper.toEntity(request);
        eMemoApproval.setLevel(level);
        eMemoApproval.setOfficer(officer);

        eMemoApprovalRepo.save(eMemoApproval);

        return eMemoApprovalMapper.toResponse(eMemoApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public EmemoApprovalResponse updateEMemoApproval(UUID memoId, EMemoApprovalRequest request) {
        EMemoApproval eMemoApproval = eMemoApprovalRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + " not found"));

        if (eMemoApprovalRepo.existsByEmemoTypeAndLevel_IdAndIdNot(
                request.ememoType(),
                request.levelId(),
                memoId
        )) {
            throw new AlreadyExists("Approval level already exists for this ememo type");
        }

        Level level = levelRepo.findById(request.levelId())
                .orElseThrow(() -> new NotFound(request.levelId() + " not found"));

        User officer = userRepo.findById(request.officerId())
                .orElseThrow(() -> new NotFound(request.officerId() + " not found"));

        eMemoApprovalMapper.updateEntityFromRequest(request, eMemoApproval);
        eMemoApproval.setLevel(level);
        eMemoApproval.setOfficer(officer);

        eMemoApprovalRepo.save(eMemoApproval);

        return eMemoApprovalMapper.toResponse(eMemoApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteEMemoApproval(UUID memoId) {
        EMemoApproval eMemoApproval = eMemoApprovalRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + " not found"));

        eMemoApprovalRepo.delete(eMemoApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public EmemoApprovalResponse getEmemoApproval(UUID memoId) {
        EMemoApproval eMemoApproval = eMemoApprovalRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + " not found"));

       return eMemoApprovalMapper.toResponse(eMemoApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<EmemoApprovalResponse> getAllEmemoApprovals(Pageable pageable) {
        Page<EMemoApproval> page = eMemoApprovalRepo.findAll(pageable);

        return page.map(eMemoApprovalMapper::toResponse);
    }
}
