package io.github.vikr4m.hrms.auth.dto;

import java.util.Set;
import java.util.UUID;

public record LoginResponse(
        UUID userId,
        String username,
        String accessToken,
        String tokenType,
        long expiresIn,
        Set<String> roles,
        Set<String> permissions
) {
}
