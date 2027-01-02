package app.saddleup.user.domain;

import app.saddleup.user.api.UserId;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    private static final int MAX_NAME_LENGTH = 50;

    @EmbeddedId
    @AttributeOverride(
            name = "value",
            column = @Column(name = "id", nullable = false)
    )
    private UserId id;

    @Column(name = "first_name", nullable = false, length = MAX_NAME_LENGTH)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = MAX_NAME_LENGTH)
    private String lastName;

    @Embedded
    @AttributeOverride(
            name = "value",
            column = @Column(
                    name = "email",
                    nullable = false,
                    unique = true,
                    length = 254
            )
    )
    private EmailAddress email;

    @Embedded
    @AttributeOverride(
            name = "value",
            column = @Column(name = "phone_number", length = 9)
    )
    private PhoneNumber phoneNumber;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountStatus status;

    @Version
    @Column(nullable = false)
    private Long version;

    private User(
            UserId id,
            String firstName,
            String lastName,
            EmailAddress email,
            PhoneNumber phoneNumber,
            String passwordHash,
            Role role,
            AccountStatus status
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.passwordHash = passwordHash;
        this.role = role;
        this.status = status;
    }

    public static User register(
            String firstName,
            String lastName,
            EmailAddress email,
            PhoneNumber phoneNumber,
            String passwordHash,
            Role role
    ) {
        validateName(firstName, "First name");
        validateName(lastName, "Last name");

        if (email == null) {
            throw new IllegalArgumentException("Email is required");
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash is required");
        }

        if (role != Role.RIDER && role != Role.STABLE_OWNER) {
            throw new IllegalArgumentException("Invalid registration role");
        }

        return new User(
                UserId.generate(),
                firstName,
                lastName,
                email,
                phoneNumber,
                passwordHash,
                role,
                AccountStatus.ACTIVE
        );
    }

    private static void validateName(String name, String fieldName) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    fieldName + " cannot exceed " + MAX_NAME_LENGTH + " characters"
            );
        }
    }
}