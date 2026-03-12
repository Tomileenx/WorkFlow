package com.workflow.demo.role;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface RoleRepo extends JpaRepository<Role, UUID> {
      boolean existsByNameIgnoreCase(String name);

      Optional<Role> findByName(String name);

      Set<Role> findByNameInIgnoreCase(Set<String> names);
}
