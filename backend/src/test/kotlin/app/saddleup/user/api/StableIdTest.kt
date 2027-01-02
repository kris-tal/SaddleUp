package app.saddleup.stable.api

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.UUID

class StableIdTest {

    @Test
    fun `should create stable id from UUID`() {
        val uuid = UUID.randomUUID()

        assertEquals(uuid, StableId(uuid).value())
    }

    @Test
    fun `should reject null UUID`() {
        assertThrows(IllegalArgumentException::class.java) {
            StableId(null)
        }
    }

    @Test
    fun `should compare stable ids by value`() {
        val uuid = UUID.randomUUID()

        assertEquals(StableId(uuid), StableId(uuid))
    }

    @Test
    fun `should generate unique stable ids`() {
        assertNotEquals(StableId.generate(), StableId.generate())
    }
}