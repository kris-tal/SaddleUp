package app.saddleup.user.adapter.persistence;

import app.saddleup.user.api.UserId;
import app.saddleup.user.domain.EmailAddress;
import app.saddleup.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface SpringDataUserRepository extends JpaRepository<User, UserId> {
    
    Optional<User> findByEmail(EmailAddress email);

    boolean existsByEmail(EmailAddress email);
}
