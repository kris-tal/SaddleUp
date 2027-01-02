package app.saddleup.user.api;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public record UserId(UUID value) {

    public UserId {
        if (value == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
    }

    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }
}