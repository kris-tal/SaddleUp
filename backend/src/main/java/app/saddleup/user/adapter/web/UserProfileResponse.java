package app.saddleup.user.adapter.web;

import app.saddleup.user.domain.Role;

import java.util.UUID;

public record UserProfileResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Role role,
        Long version
) {
}