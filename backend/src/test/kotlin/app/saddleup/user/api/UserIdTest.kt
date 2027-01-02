package app.saddleup.user.api

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.UUID

class UserIdTest {

    @Test
    fun `should create user id from UUID`() {
        val uuid = UUID.randomUUID()

        val userId = UserId(uuid)

        assertEquals(uuid, userId.value())
    }

    @Test
    fun `should reject null UUID`() {
        assertThrows(IllegalArgumentException::class.java) {
            UserId(null)
        }
    }

    @Test
    fun `should be equal when UUID values are equal`() {
        val uuid = UUID.randomUUID()

        assertEquals(UserId(uuid), UserId(uuid))
    }

    @Test
    fun `should generate a random UUID v4`() {
        val userId = UserId.generate()

        assertNotNull(userId.value())
        assertEquals(4, userId.value().version())
    }
}