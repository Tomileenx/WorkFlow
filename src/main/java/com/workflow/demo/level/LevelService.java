package com.workflow.demo.level;

import com.workflow.demo.department.*;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LevelService {
    private final LevelRepo levelRepo;
    private final LevelMapper levelMapper;

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public LevelResponse createLevel(LevelRequest request) {
        if (levelRepo.existsByLevel(request.level())) {
            throw new AlreadyExists(request.level() + " already exists");
        }

        Level level = levelMapper.toEntity(request);
        level.setCreatedAt(Instant.now());

        levelRepo.save(level);

        return levelMapper.toResponse(level);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public LevelResponse updateLevel(UUID levelId, LevelRequest request) {
        Level level = levelRepo.findById(levelId)
                .orElseThrow(() -> new NotFound(levelId + " not found"));

        if (!level.getLevel().equals(request.level())
                && levelRepo.existsByLevel(request.level())) {
            throw new AlreadyExists("Level already created");
        }

        levelMapper.updateEntityFromRequest(request, level);
        level.setUpdatedAt(Instant.now());

        return levelMapper.toResponse(level);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public void deleteLevel(UUID levelId) {
        Level level = levelRepo.findById(levelId)
                .orElseThrow(() -> new NotFound(levelId + " not found"));

        levelRepo.delete(level);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public LevelResponse getLevel(UUID levelId) {
        Level level = levelRepo.findById(levelId)
                .orElseThrow(() -> new NotFound(levelId + " not found"));

        return levelMapper.toResponse(level);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<LevelResponse> getAllLevel(Pageable pageable) {
        Page<Level> page = levelRepo.findAll(pageable);

        return page.map(levelMapper::toResponse);
    }
}
