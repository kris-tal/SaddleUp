package app.saddleup.stable.application;

import app.saddleup.stable.application.port.StableRepository;
import app.saddleup.stable.domain.Stable;
import app.saddleup.user.api.StableOwnerRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class StableOwnerRegisteredListener {

    private final StableRepository stableRepository;

    @EventListener
    public void on(StableOwnerRegisteredEvent event) {
        var stable = Stable.create(event.ownerId());
        stableRepository.save(stable);
    }
}