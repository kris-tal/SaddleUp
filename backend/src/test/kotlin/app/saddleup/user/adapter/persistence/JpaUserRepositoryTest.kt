package app.saddleup.user.adapter.persistence

import app.saddleup.TestcontainersConfiguration
import app.saddleup.user.application.RegistrationException
import app.saddleup.user.domain.EmailAddress
import app.saddleup.user.domain.PhoneNumber
import app.saddleup.user.domain.Role
import app.saddleup.user.domain.User
import jakarta.persistence.EntityManager
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest
import org.springframework.context.annotation.Import

@DataJpaTest
@Import(
    TestcontainersConfiguration::class,
    JpaUserRepository::class
)
class JpaUserRepositoryTest {

    @Autowired
    private lateinit var repository: JpaUserRepository

    @Autowired
    private lateinit var entityManager: EntityManager

    @Test
    fun `should save and retrieve user by id`() {
        val user = createUser()

        repository.save(user)
        entityManager.flush()
        entityManager.clear()

        val result = repository.findById(user.id).orElseThrow()

        assertAll(
            { assertEquals(user.id, result.id) },
            { assertEquals(user.firstName, result.firstName) },
            { assertEquals(user.lastName, result.lastName) },
            { assertEquals(user.email, result.email) },
            { assertEquals(user.phoneNumber, result.phoneNumber) },
            { assertEquals(user.passwordHash, result.passwordHash) },
            { assertEquals(user.role, result.role) },
            { assertEquals(user.status, result.status) },
            { assertNotNull(result.version) }
        )
    }

    @Test
    fun `should save user without phone number`() {
        val user = createUser(phoneNumber = null)

        repository.save(user)
        entityManager.flush()
        entityManager.clear()

        val result = repository.findById(user.id).orElseThrow()

        assertNull(result.phoneNumber)
    }

    @Test
    fun `should find user by email`() {
        val user = createUser()

        repository.save(user)
        entityManager.flush()
        entityManager.clear()

        val result = repository.findByEmail(
            EmailAddress("Anna@Example.COM")
        ).orElseThrow()

        assertEquals(user.id, result.id)
    }

    @Test
    fun `should check if user exists by email`() {
        val user = createUser()

        repository.save(user)
        entityManager.flush()
        entityManager.clear()

        assertTrue(repository.existsByEmail(user.email))
        assertFalse(
            repository.existsByEmail(
                EmailAddress("unknown@example.com")
            )
        )
    }

    @Test
    fun `should reject users with duplicate email`() {
        val firstUser = User.register(
            "Anna", "Kowalska",
            EmailAddress("anna@example.com"),
            null, "hashed-password", Role.RIDER
        )

        val secondUser = User.register(
            "Maria", "Nowak",
            EmailAddress("anna@example.com"),
            null, "hashed-password", Role.RIDER
        )

        repository.save(firstUser)

        assertThrows(RegistrationException::class.java) {
            repository.save(secondUser)
        }
    }

    private fun createUser(
        phoneNumber: PhoneNumber? = PhoneNumber("123456789")
    ): User = User.register(
        "Anna",
        "Kowalska",
        EmailAddress("anna@example.com"),
        phoneNumber,
        "example-password-hash",
        Role.RIDER
    )
}