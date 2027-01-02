package app.saddleup.stable.adapter.persistence;

import app.saddleup.stable.api.StableId;
import app.saddleup.stable.domain.Stable;
import org.springframework.data.jpa.repository.JpaRepository;

interface SpringDataStableRepository
        extends JpaRepository<Stable, StableId> {
}