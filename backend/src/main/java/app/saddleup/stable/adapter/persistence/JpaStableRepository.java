package app.saddleup.stable.adapter.persistence;

import app.saddleup.stable.application.port.StableRepository;
import app.saddleup.stable.domain.Stable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class JpaStableRepository implements StableRepository {

    private final SpringDataStableRepository repository;

    @Override
    public void save(Stable stable) {
        repository.save(stable);
    }
}