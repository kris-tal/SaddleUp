package app.saddleup.user.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import org.junit.jupiter.params.provider.NullAndEmptySource
import org.junit.jupiter.params.provider.ValueSource

class UserTest {

    private val email = EmailAddress("anna@example.com")
    private val phone = PhoneNumber("123456789")
    private val passwordHash = "example-password-hash"

    @ParameterizedTest
    @EnumSource(
        value = Role::class,
        names = ["RIDER", "STABLE_OWNER"]
    )
    fun `should register active user`(role: Role) {
        val user = User.register(
            "Anna",
            "Kowalska",
            email,
            phone,
            passwordHash,
            role
        )

        assertAll(
            { assertNotNull(user.id) },
            { assertEquals("Anna", user.firstName) },
            { assertEquals("Kowalska", user.lastName) },
            { assertEquals(email, user.email) },
            { assertEquals(phone, user.phoneNumber) },
            { assertEquals(passwordHash, user.passwordHash) },
            { assertEquals(role, user.role) },
            { assertEquals(AccountStatus.ACTIVE, user.status) }
        )
    }

    @Test
    fun `should register user without phone number`() {
        val user = User.register(
            "Anna", "Kowalska", email,
            null, passwordHash, Role.RIDER
        )

        assertNull(user.phoneNumber)
    }

    @Test
    fun `should reject admin registration`() {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                "Anna", "Kowalska", email,
                phone, passwordHash, Role.ADMIN
            )
        }
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = [" ", "   "])
    fun `should reject invalid first name`(name: String?) {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                name, "Kowalska", email,
                phone, passwordHash, Role.RIDER
            )
        }
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = [" ", "   "])
    fun `should reject invalid last name`(name: String?) {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                "Anna", name, email,
                phone, passwordHash, Role.RIDER
            )
        }
    }

    @Test
    fun `should reject names longer than 50 characters`() {
        val name = "a".repeat(51)

        assertAll(
            {
                assertThrows(IllegalArgumentException::class.java) {
                    User.register(
                        name, "Kowalska", email,
                        phone, passwordHash, Role.RIDER
                    )
                }
            },
            {
                assertThrows(IllegalArgumentException::class.java) {
                    User.register(
                        "Anna", name, email,
                        phone, passwordHash, Role.RIDER
                    )
                }
            }
        )
    }

    @Test
    fun `should reject missing email`() {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                "Anna", "Kowalska", null,
                phone, passwordHash, Role.RIDER
            )
        }
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = [" "])
    fun `should reject missing password hash`(hash: String?) {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                "Anna", "Kowalska", email,
                phone, hash, Role.RIDER
            )
        }
    }

    @Test
    fun `should reject missing role`() {
        assertThrows(IllegalArgumentException::class.java) {
            User.register(
                "Anna", "Kowalska", email,
                phone, passwordHash, null
            )
        }
    }
}