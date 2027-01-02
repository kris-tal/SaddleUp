package app.saddleup.user.domain;

import jakarta.persistence.Embeddable;

import java.util.Locale;
import java.util.regex.Pattern;

@Embeddable
public record EmailAddress(String value) {

    private static final int MAX_LENGTH = 254;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+$");

    public EmailAddress {
        if (value == null) {
            throw new IllegalArgumentException("Email address cannot be null");
        }

        value = value.strip().toLowerCase(Locale.ROOT);

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Email address is too long");
        }

        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email address");
        }
    }
}