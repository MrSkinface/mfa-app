package ua.mike.mfa.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record LoginRequest(@NotNull @Email String email, @NotNull @Size(min = 6) String password, Boolean mfa) { }