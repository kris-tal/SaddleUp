package app.saddleup.user.application

import app.saddleup.user.api.StableOwnerRegisteredEvent
import app.saddleup.user.application.port.PasswordHasher
import app.saddleup.user.application.port.UserRepository
import app.saddleup.user.domain.AccountStatus
import app.saddleup.user.domain.EmailAddress
import app.saddleup.user.domain.PhoneNumber
import app.saddleup.user.domain.Role
import app.saddleup.user.domain.User
import io.mockk.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.springframework.context.ApplicationEventPublisher

class RegistrationServiceTest {

    private val userRepository = mockk<UserRepository>()
    private val passwordHasher = mockk<PasswordHasher>()
    private val eventPublisher = mockk<ApplicationEventPublisher>()

    private val service = RegistrationService(
        userRepository,
        passwordHasher,
        eventPublisher
    )

    private val command = RegistrationCommand(
        "Anna",
        "Kowalska",
        "Anna@Example.COM",
        "123456789",
        "test-password-123",
        Role.RIDER
    )

    @Test
    fun `should register user with hashed password`() {
        val savedUser = slot<User>()

        every {
            userRepository.existsByEmail(
                EmailAddress("anna@example.com")
            )
        } returns false

        every {
            passwordHasher.hash(command.password())
        } returns "hashed-password"

        every {
            userRepository.save(capture(savedUser))
        } just Runs

        val result = service.register(command)

        val user = savedUser.captured

        assertAll(
            { assertEquals(user.id, result) },
            { assertEquals("Anna", user.firstName) },
            { assertEquals("Kowalska", user.lastName) },
            { assertEquals(EmailAddress("anna@example.com"), user.email) },
            { assertEquals(PhoneNumber("123456789"), user.phoneNumber) },
            { assertEquals("hashed-password", user.passwordHash) },
            { assertEquals(Role.RIDER, user.role) },
            { assertEquals(AccountStatus.ACTIVE, user.status) }
        )

        verify(exactly = 1) {
            userRepository.save(any())
        }

        verify {
            eventPublisher wasNot Called
        }
    }

    @Test
    fun `should reject registration when email is already taken`() {
        every {
            userRepository.existsByEmail(
                EmailAddress("anna@example.com")
            )
        } returns true

        val exception = assertThrows(RegistrationException::class.java) {
            service.register(command)
        }

        assertEquals(
            "Email address is already registered",
            exception.message
        )

        verify(exactly = 0) {
            passwordHasher.hash(any())
            userRepository.save(any())
        }
    }

    @ParameterizedTest
    @ValueSource(ints = [0, 14, 129])
    fun `should reject invalid password length`(length: Int) {
        val invalidCommand = RegistrationCommand(
            command.firstName(),
            command.lastName(),
            command.email(),
            command.phoneNumber(),
            "a".repeat(length),
            command.role()
        )

        assertThrows(IllegalArgumentException::class.java) {
            service.register(invalidCommand)
        }

        verify(exactly = 0) {
            passwordHasher.hash(any())
            userRepository.save(any())
        }
    }

    @Test
    fun `should register user without phone number`() {
        val savedUser = slot<User>()

        val commandWithoutPhone = RegistrationCommand(
            command.firstName(),
            command.lastName(),
            command.email(),
            null,
            command.password(),
            command.role()
        )

        every {
            userRepository.existsByEmail(any())
        } returns false

        every {
            passwordHasher.hash(any())
        } returns "hashed-password"

        every {
            userRepository.save(capture(savedUser))
        } just Runs

        service.register(commandWithoutPhone)

        assertNull(savedUser.captured.phoneNumber)
    }

    @Test
    fun `should publish event when stable owner is registered`() {
        val ownerCommand = RegistrationCommand(
            "Anna",
            "Kowalska",
            "Anna@Example.COM",
            "123456789",
            "test-password-123",
            Role.STABLE_OWNER
        )

        every {
            userRepository.existsByEmail(EmailAddress("anna@example.com"))
        } returns false

        every {
            passwordHasher.hash(ownerCommand.password())
        } returns "hashed-password"

        every {
            userRepository.save(any())
        } just Runs

        every {
            eventPublisher.publishEvent(any<StableOwnerRegisteredEvent>())
        } just Runs

        val userId = service.register(ownerCommand)

        verify(exactly = 1) {
            eventPublisher.publishEvent(
                StableOwnerRegisteredEvent(userId)
            )
        }

        verifyOrder {
            userRepository.save(any())
            eventPublisher.publishEvent(
                StableOwnerRegisteredEvent(userId)
            )
        }
    }
}