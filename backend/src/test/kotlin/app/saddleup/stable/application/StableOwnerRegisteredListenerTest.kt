package app.saddleup.stable.application

import app.saddleup.stable.application.port.StableRepository
import app.saddleup.stable.domain.Stable
import app.saddleup.user.api.StableOwnerRegisteredEvent
import app.saddleup.user.api.UserId
import io.mockk.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class StableOwnerRegisteredListenerTest {

    private val stableRepository = mockk<StableRepository>()

    private val listener =
        StableOwnerRegisteredListener(stableRepository)

    @Test
    fun `should create stable when owner is registered`() {
        val ownerId = UserId.generate()
        val event = StableOwnerRegisteredEvent(ownerId)
        val stableSlot = slot<Stable>()

        every {
            stableRepository.save(capture(stableSlot))
        } just Runs

        listener.on(event)

        val stable = stableSlot.captured

        assertAll(
            { assertNotNull(stable.id) },
            { assertEquals(ownerId, stable.ownerId) },
            { assertFalse(stable.isDiscoverable) }
        )

        verify(exactly = 1) {
            stableRepository.save(any())
        }
    }
}