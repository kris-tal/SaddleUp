package app.saddleup.user.adapter.web

import app.saddleup.security.SecurityConfiguration
import app.saddleup.user.api.UserId
import app.saddleup.user.application.RegistrationCommand
import app.saddleup.user.application.RegistrationException
import app.saddleup.user.application.RegistrationService
import app.saddleup.user.domain.Role
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post

@Import(SecurityConfiguration::class)
@WebMvcTest(RegistrationController::class)
class RegistrationControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var registrationService: RegistrationService

    private val validRequest = """
        {
            "firstName": "Anna",
            "lastName": "Kowalska",
            "email": "anna@example.com",
            "phoneNumber": "123456789",
            "password": "test-password-123",
            "role": "RIDER"
        }
    """.trimIndent()

    @Test
    fun `should register user and return created status`() {
        val userId = UserId.generate()

        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            "anna@example.com",
            "123456789",
            "test-password-123",
            Role.RIDER
        )

        `when`(registrationService.register(command))
            .thenReturn(userId)

        mockMvc.post("/api/auth/register") {
            with(csrf())
            contentType = MediaType.APPLICATION_JSON
            content = validRequest
        }.andExpect {
            status { isCreated() }
            jsonPath("$.userId") {
                value(userId.value().toString())
            }
        }

        verify(registrationService).register(command)
    }

    @Test
    fun `should reject invalid email`() {
        mockMvc.post("/api/auth/register") {
            with(csrf())
            contentType = MediaType.APPLICATION_JSON
            content = validRequest.replace(
                "anna@example.com", "invalid-email"
            )
        }.andExpect {
            status { isBadRequest() }
        }

        verifyNoInteractions(registrationService)
    }

    @Test
    fun `should reject too short password`() {
        mockMvc.post("/api/auth/register") {
            with(csrf())
            contentType = MediaType.APPLICATION_JSON
            content = validRequest.replace(
                "test-password-123", "abc"
            )
        }.andExpect {
            status { isBadRequest() }
        }

        verifyNoInteractions(registrationService)
    }

    @Test
    fun `should return conflict when email is already registered`() {
        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            "anna@example.com",
            "123456789",
            "test-password-123",
            Role.RIDER
        )

        `when`(registrationService.register(command))
            .thenThrow(
                RegistrationException("Email address is already registered")
            )

        mockMvc.post("/api/auth/register") {
            with(csrf())
            contentType = MediaType.APPLICATION_JSON
            content = validRequest
        }.andExpect {
            status { isConflict() }
            jsonPath("$.message") {
                value("Email address is already registered")
            }
        }
    }

    @Test
    fun `should reject admin registration`() {
        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            "anna@example.com",
            "123456789",
            "test-password-123",
            Role.ADMIN
        )

        `when`(registrationService.register(command))
            .thenThrow(IllegalArgumentException("Invalid registration role"))

        mockMvc.post("/api/auth/register") {
            with(csrf())
            contentType = MediaType.APPLICATION_JSON
            content = validRequest.replace("RIDER", "ADMIN")
        }.andExpect {
            status { isBadRequest() }
        }
    }

    @Test
    fun `should reject registration without csrf token`() {
        mockMvc.post("/api/auth/register") {
            contentType = MediaType.APPLICATION_JSON
            content = validRequest
        }.andExpect {
            status { isForbidden() }
        }

        verifyNoInteractions(registrationService)
    }
}