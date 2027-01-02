package app.saddleup.user.application;

import app.saddleup.user.api.StableOwnerRegisteredEvent;
import app.saddleup.user.api.UserId;
import app.saddleup.user.application.port.PasswordHasher;
import app.saddleup.user.application.port.UserRepository;
import app.saddleup.user.domain.EmailAddress;
import app.saddleup.user.domain.PhoneNumber;
import app.saddleup.user.domain.Role;
import app.saddleup.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private static final int MIN_PASSWORD_LENGTH = 15;
    private static final int MAX_PASSWORD_LENGTH = 128;

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public UserId register(RegistrationCommand command) {
        validatePassword(command.password());

        var email = new EmailAddress(command.email());

        if (userRepository.existsByEmail(email)) {
            throw new RegistrationException(
                    "Email address is already registered"
            );
        }

        var phoneNumber = command.phoneNumber() == null
                ? null
                : new PhoneNumber(command.phoneNumber());

        var passwordHash = passwordHasher.hash(command.password());

        var user = User.register(
                command.firstName(),
                command.lastName(),
                email,
                phoneNumber,
                passwordHash,
                command.role()
        );

        userRepository.save(user);

        if (user.getRole() == Role.STABLE_OWNER) {
            eventPublisher.publishEvent(
                    new StableOwnerRegisteredEvent(user.getId())
            );
        }

        return user.getId();
    }

    private void validatePassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }

        if (password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must contain at least " + MIN_PASSWORD_LENGTH + " characters"
            );
        }

        if (password.length() > MAX_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must not exceed " + MAX_PASSWORD_LENGTH + " characters"
            );
        }
    }
}