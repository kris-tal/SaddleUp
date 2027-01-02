package app.saddleup.stable.api;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public record StableId(UUID value) {

    public StableId {
        if (value == null) {
            throw new IllegalArgumentException("Stable ID cannot be null");
        }
    }

    public static StableId generate() {
        return new StableId(UUID.randomUUID());
    }
}