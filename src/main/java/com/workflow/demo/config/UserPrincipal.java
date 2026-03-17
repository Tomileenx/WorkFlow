package com.workflow.demo.config;

import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.user.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
public class UserPrincipal implements UserDetails {
    private final User user;

    public User getUser() {
        return user;
    }

    public String getEmail() {
        return user.getEmail();
    }

    public UUID getId() {
        return user.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        var roles = user.getUserRoles().stream()
                .map(userRole -> "ROLE_" + userRole.getRole().getName().toUpperCase())
                .toList();
        System.out.println("User authorities: " + roles);

        return user.getUserRoles().stream()
                .map(userRole ->
                        new SimpleGrantedAuthority("ROLE_" + userRole.getRole().getName().toUpperCase()))
                .toList();
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.getAccountStatus() == AccountStatus.ACTIVE;
    }
}
