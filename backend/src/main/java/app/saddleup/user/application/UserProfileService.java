package app.saddleup.user.application;

import app.saddleup.user.application.port.UserRepository;
import app.saddleup.user.domain.EmailAddress;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserProfile getProfile(String email) {
        var user = userRepository.findByEmail(new EmailAddress(email))
                .orElseThrow(() ->
                        new IllegalStateException("Authenticated user not found"));

        return new UserProfile(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail().value(),
                user.getPhoneNumber() == null
                        ? null
                        : user.getPhoneNumber().value(),
                user.getRole(),
                user.getVersion()
        );
    }
}