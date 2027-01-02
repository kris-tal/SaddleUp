package app.saddleup.user.domain;

import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

@Embeddable
public record PhoneNumber(String value) {

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("[0-9]{9}");

    public PhoneNumber {
        if (value == null || !PHONE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
}