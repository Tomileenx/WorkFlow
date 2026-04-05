package com.workflow.demo.resignationForm;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ResignationFormRepo extends JpaRepository<ResignationForm, UUID> {
    boolean existsByUser_Id(UUID userId);

    Optional<ResignationForm> findByIdAndUser_Id(UUID id, UUID userId);

    Optional<ResignationForm> findByUser_Id(UUID userId);
}
