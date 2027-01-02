package app.saddleup.user.adapter.web;

import app.saddleup.user.domain.Role;
import jakarta.validation.constraints.*;

public record RegistrationRequest(

        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name must not exceed 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name must not exceed 50 characters")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        @Size(max = 254, message = "Email must not exceed 254 characters")
        String email,

        @Pattern(
                regexp = "[0-9]{9}",
                message = "Phone number must contain exactly 9 digits"
        )
        String phoneNumber,

        @NotEmpty(message = "Password is required")
        @Size(min = 15, message = "Password must contain at least 15 characters")
        @Size(max = 128, message = "Password must not exceed 128 characters")
        String password,

        @NotNull(message = "Role is required")
        Role role

) {
}