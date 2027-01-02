package app.saddleup.user.application;

import app.saddleup.user.domain.Role;

public record RegistrationCommand(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String password,
        Role role
) {
}