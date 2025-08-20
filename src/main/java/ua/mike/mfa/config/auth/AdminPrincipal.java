package ua.mike.mfa.config.auth;

import lombok.Builder;

import java.security.Principal;

@Builder
public record AdminPrincipal(Long id, String email) implements Principal {

    @Override
    public String getName() {
        return this.email();
    }
}