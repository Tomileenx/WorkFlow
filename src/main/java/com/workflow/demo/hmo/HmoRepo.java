package com.workflow.demo.hmo;

import com.workflow.demo.hmoSetup.HmoSetup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HmoRepo extends JpaRepository<Hmo, UUID> {
    boolean existsByHmoServiceProvider(String hmoServiceProvider);
}
