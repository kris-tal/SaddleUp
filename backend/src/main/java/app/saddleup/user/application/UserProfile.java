package app.saddleup.user.application;

import app.saddleup.user.api.UserId;
import app.saddleup.user.domain.Role;

public record UserProfile(
        UserId id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Role role,
        Long version
) {
}