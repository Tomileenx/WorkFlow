package com.workflow.demo.hmoApplication;

import com.workflow.demo.hmo.Hmo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface HmoApplicationRepo extends JpaRepository<HmoApplication, UUID> {
    boolean existsByUser_IdAndHmo_Id(UUID userId, UUID hmoId);
    Optional<HmoApplication> findByIdAndUser_Id(UUID id, UUID userId);
    Page<HmoApplication> findAllByUser_Id(Pageable pageable, UUID userId);
}
