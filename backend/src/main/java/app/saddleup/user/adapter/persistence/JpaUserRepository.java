package app.saddleup.user.adapter.persistence;

import app.saddleup.user.api.UserId;
import app.saddleup.user.application.RegistrationException;
import app.saddleup.user.application.port.UserRepository;
import app.saddleup.user.domain.EmailAddress;
import app.saddleup.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
class JpaUserRepository implements UserRepository {

    private final SpringDataUserRepository repository;

    @Override
    public void save(User user) {
        try {
            repository.saveAndFlush(user);
        } catch (DataIntegrityViolationException exception) {
            if (exception.getCause() instanceof ConstraintViolationException violation
                    && "uc_users_email".equals(violation.getConstraintName())) {
                throw new RegistrationException(
                        "Email address is already registered"
                );
            }

            throw exception;
        }
    }

    @Override
    public Optional<User> findById(UserId id) {
        return repository.findById(id);
    }

    @Override
    public Optional<User> findByEmail(EmailAddress email) {
        return repository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(EmailAddress email) {
        return repository.existsByEmail(email);
    }
}