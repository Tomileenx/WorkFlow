package com.workflow.demo.hmoSetup;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.hmo.Hmo;
import com.workflow.demo.hmo.HmoRepo;
import com.workflow.demo.holidayManagement.*;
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
public class HmoSetupService {
    private final HmoSetupRepo hmoSetupRepo;
    private final HmoSetupMapper hmoSetupMapper;
    private final UserRepo userRepo;
    private final HmoRepo hmoRepo;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HmoSetupResponse addSetup(HmoSetupRequest request) {
        if (hmoSetupRepo.existsByUser_Id(request.userId())) {
            throw new AlreadyExists(request.userId() + " already exists");
        }

        User user = userRepo.findById(request.userId())
                .orElseThrow(() -> new NotFound(request.userId() + " not found"));

        Hmo hmo = hmoRepo.findById(request.hmoId())
                .orElseThrow(() -> new NotFound(request.hmoId() + " not found"));

        HmoSetup setup = hmoSetupMapper.toEntity(request);
        setup.setUser(user);
        setup.setHmo(hmo);
        hmoSetupRepo.save(setup);

        return hmoSetupMapper.toResponse(setup);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HmoSetupResponse updateSetup(UUID setupId, HmoSetupRequest request) {
        HmoSetup setup = hmoSetupRepo.findById(setupId)
                .orElseThrow(() -> new NotFound(setupId + " not found"));

        if (!setup.getUser().getId().equals(request.userId()) &&
                hmoSetupRepo.existsByUser_Id(request.userId())) {
            throw new AlreadyExists("User already has a setup");
        }

        User user = userRepo.findById(request.userId())
                .orElseThrow(() -> new NotFound(request.userId() + " not found"));

        Hmo hmo = hmoRepo.findById(request.hmoId())
                .orElseThrow(() -> new NotFound(request.hmoId() + " not found"));

        hmoSetupMapper.updateEntityFromRequest(request, setup);
        setup.setUser(user);
        setup.setHmo(hmo);
        hmoSetupRepo.save(setup);

        return hmoSetupMapper.toResponse(setup);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public HmoSetupResponse getSetup(UUID setupId) {
        HmoSetup setup = hmoSetupRepo.findById(setupId)
                .orElseThrow(() -> new NotFound(setupId + " not found"));

        return hmoSetupMapper.toResponse(setup);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<HmoSetupResponse> getAllSetup(Pageable pageable) {
        Page<HmoSetup> page = hmoSetupRepo.findAll(pageable);

        return page.map(hmoSetupMapper::toResponse);
    }

    @Transactional
    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    public void deleteSetup(UUID setupId) {
        HmoSetup setup = hmoSetupRepo.findById(setupId)
                .orElseThrow(() -> new NotFound(setupId + " not found"));

        hmoSetupRepo.delete(setup);
    }
}
