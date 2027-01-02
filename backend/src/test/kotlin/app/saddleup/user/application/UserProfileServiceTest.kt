package app.saddleup.user.application

import app.saddleup.user.application.port.UserRepository
import app.saddleup.user.domain.EmailAddress
import app.saddleup.user.domain.PhoneNumber
import app.saddleup.user.domain.Role
import app.saddleup.user.domain.User
import io.mockk.every
import io.mockk.mockk
import io.mockk.spyk
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.Optional

class UserProfileServiceTest {

    private val userRepository = mockk<UserRepository>()

    private val service = UserProfileService(userRepository)

    @Test
    fun `should return user profile`() {
        val email = EmailAddress("anna@example.com")

        val user = spyk(
            User.register(
                "Anna",
                "Kowalska",
                email,
                PhoneNumber("123456789"),
                "hashed-password",
                Role.RIDER
            )
        )
        every { user.version } returns 0L
        every {
            userRepository.findByEmail(email)
        } returns Optional.of(user)

        val profile = service.getProfile(email.value())

        assertEquals(user.id, profile.id())
        assertEquals("Anna", profile.firstName())
        assertEquals("Kowalska", profile.lastName())
        assertEquals(email.value(), profile.email())
        assertEquals("123456789", profile.phoneNumber())
        assertEquals(Role.RIDER, profile.role())
        assertEquals(user.version, profile.version())
    }

    @Test
    fun `should return profile without phone number`() {
        val email = EmailAddress("anna@example.com")

        val user = User.register(
            "Anna",
            "Kowalska",
            email,
            null,
            "hashed-password",
            Role.RIDER
        )

        every {
            userRepository.findByEmail(email)
        } returns Optional.of(user)

        val profile = service.getProfile(email.value())

        assertNull(profile.phoneNumber())
    }

    @Test
    fun `should reject unknown user`() {
        val email = EmailAddress("unknown@example.com")

        every {
            userRepository.findByEmail(email)
        } returns Optional.empty()

        assertThrows<IllegalStateException> {
            service.getProfile(email.value())
        }
    }
}