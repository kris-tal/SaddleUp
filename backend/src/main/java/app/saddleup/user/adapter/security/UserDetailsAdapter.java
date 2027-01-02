package app.saddleup.user.adapter.security;

import app.saddleup.user.application.port.UserRepository;
import app.saddleup.user.domain.AccountStatus;
import app.saddleup.user.domain.EmailAddress;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class UserDetailsAdapter implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        EmailAddress email;

        try {
            email = new EmailAddress(username);
        } catch (IllegalArgumentException exception) {
            throw new UsernameNotFoundException("User not found, invalid email", exception);
        }

        var user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return User.withUsername(user.getEmail().value())
                .password(user.getPasswordHash())
                .roles(user.getRole().name())
                .disabled(user.getStatus() != AccountStatus.ACTIVE)
                .build();
    }
}