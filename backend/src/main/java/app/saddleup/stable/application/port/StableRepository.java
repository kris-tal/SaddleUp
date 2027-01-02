package app.saddleup.stable.application.port;

import app.saddleup.stable.domain.Stable;

public interface StableRepository {

    void save(Stable stable);
}