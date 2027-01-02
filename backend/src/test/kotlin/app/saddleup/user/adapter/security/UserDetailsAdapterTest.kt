package app.saddleup.user.adapter.security

import app.saddleup.user.application.port.UserRepository
import app.saddleup.user.domain.EmailAddress
import app.saddleup.user.domain.Role
import app.saddleup.user.domain.User
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import org.springframework.security.core.userdetails.UsernameNotFoundException
import java.util.Optional

class UserDetailsAdapterTest {

    private val userRepository = mockk<UserRepository>()

    private val adapter = UserDetailsAdapter(userRepository)

    @ParameterizedTest
    @EnumSource(Role::class, names = ["RIDER", "STABLE_OWNER"])
    fun `should load active user by email`(role: Role) {
        val email = EmailAddress("anna@example.com")

        val user = User.register(
            "Anna",
            "Kowalska",
            email,
            null,
            "hashed-password",
            role
        )

        every {
            userRepository.findByEmail(email)
        } returns Optional.of(user)

        val details = adapter.loadUserByUsername(" ANNA@example.com ")

        assertEquals("anna@example.com", details.username)
        assertEquals("hashed-password", details.password)
        assertTrue(details.isEnabled)
        assertEquals(
            setOf("ROLE_${role.name}"),
            details.authorities.map { it.authority }.toSet()
        )

        verify(exactly = 1) {
            userRepository.findByEmail(email)
        }
    }

    @Test
    fun `should reject unknown user`() {
        val email = EmailAddress("unknown@example.com")

        every {
            userRepository.findByEmail(email)
        } returns Optional.empty()

        assertThrows<UsernameNotFoundException> {
            adapter.loadUserByUsername("unknown@example.com")
        }
    }

    @Test
    fun `should reject invalid email`() {
        assertThrows<UsernameNotFoundException> {
            adapter.loadUserByUsername("invalid-email")
        }

        verify(exactly = 0) {
            userRepository.findByEmail(any())
        }
    }
}