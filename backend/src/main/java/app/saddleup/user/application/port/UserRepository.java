package app.saddleup.user.application.port;

import app.saddleup.user.api.UserId;
import app.saddleup.user.domain.EmailAddress;
import app.saddleup.user.domain.User;

import java.util.Optional;

public interface UserRepository {

    void save(User user);

    Optional<User> findById(UserId id);

    Optional<User> findByEmail(EmailAddress email);

    boolean existsByEmail(EmailAddress email);
}