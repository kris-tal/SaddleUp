package app.saddleup.stable.domain

import app.saddleup.user.api.UserId
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class StableTest {

    @Test
    fun `should create undiscoverable stable for owner`() {
        val ownerId = UserId.generate()

        val stable = Stable.create(ownerId)

        assertAll(
            { assertNotNull(stable.id) },
            { assertEquals(ownerId, stable.ownerId) },
            { assertFalse(stable.isDiscoverable) }
        )
    }

    @Test
    fun `should reject stable without owner`() {
        assertThrows(IllegalArgumentException::class.java) {
            Stable.create(null)
        }
    }
}