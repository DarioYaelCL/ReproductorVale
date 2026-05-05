package com.udelpmusic.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthDtos {

    public record LoginRequest(
        @NotBlank String username,
        @NotBlank String password
    ) {}

    public record RegisterRequest(
        @NotBlank String username,
        @NotBlank String email,
        @NotBlank String password,
        String displayName
    ) {}

    public record AuthResponse(
        String token,
        Long userId,
        String username,
        String displayName
    ) {}
}
