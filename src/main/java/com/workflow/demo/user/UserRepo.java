package com.workflow.demo.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface UserRepo extends JpaRepository<User, UUID> {
    Optional<User> findByEmailIgnoreCase(String email);
    @Query("""
    SELECT u FROM User u
    LEFT JOIN FETCH u.userRoles ur
    LEFT JOIN FETCH ur.role
    WHERE LOWER(u.email) = LOWER(:email)
""")
    Optional<User> findByEmailWithRoles(@Param("email") String email);

    boolean existsByEmailIgnoreCase(String email);

    Page<User> findByUserRoles_Role_Name(String name, Pageable pageable);
}
