package com.workflow.demo.auth;

import com.workflow.demo.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

public interface PasswordResetTokenRepo extends JpaRepository<PasswordResetToken, UUID> {
    @Query("""
         select t from PasswordResetToken t
         where t.token = :token
         and t.expiresAt > CURRENT_TIMESTAMP
    """)
    Optional<PasswordResetToken> findValidToken(@Param("token") String token);

    @Modifying
    @Transactional
    @Query("delete from PasswordResetToken t where t.user = :user")
    void deleteByUser(@Param("user") User user);
}
