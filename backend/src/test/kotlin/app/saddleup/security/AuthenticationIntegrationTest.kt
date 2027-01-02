package app.saddleup.security

import app.saddleup.TestcontainersConfiguration
import app.saddleup.user.application.RegistrationCommand
import app.saddleup.user.application.RegistrationService
import app.saddleup.user.domain.Role
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.mock.web.MockHttpSession
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf
import org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated
import org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import java.util.UUID

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration::class)
class AuthenticationIntegrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var registrationService: RegistrationService

    private lateinit var email: String

    private val password = "test-password-123"

    @BeforeEach
    fun setUp() {
        email = "${UUID.randomUUID()}@example.com"

        registrationService.register(
            RegistrationCommand(
                "Anna",
                "Kowalska",
                email,
                null,
                password,
                Role.RIDER
            )
        )
    }

    @Test
    fun `should authenticate user with valid credentials`() {
        mockMvc.post("/api/auth/login") {
            contentType = MediaType.APPLICATION_FORM_URLENCODED
            param("email", email)
            param("password", password)
            with(csrf())
        }.andExpect {
            status { isOk() }
            match(
                authenticated()
                    .withUsername(email)
                    .withRoles("RIDER")
            )
        }
    }

    @Test
    fun `should reject invalid password`() {
        mockMvc.post("/api/auth/login") {
            contentType = MediaType.APPLICATION_FORM_URLENCODED
            param("email", email)
            param("password", "incorrect-password")
            with(csrf())
        }.andExpect {
            status { isUnauthorized() }
            match(unauthenticated())
        }
    }

    @Test
    fun `should reject unknown user`() {
        mockMvc.post("/api/auth/login") {
            contentType = MediaType.APPLICATION_FORM_URLENCODED
            param("email", "unknown@example.com")
            param("password", password)
            with(csrf())
        }.andExpect {
            status { isUnauthorized() }
            match(unauthenticated())
        }
    }

    @Test
    fun `should reject login without csrf token`() {
        mockMvc.post("/api/auth/login") {
            contentType = MediaType.APPLICATION_FORM_URLENCODED
            param("email", email)
            param("password", password)
        }.andExpect {
            status { isForbidden() }
            match(unauthenticated())
        }
    }

    @Test
    fun `should logout authenticated user and invalidate session`() {
        val authenticatedSession = login()

        mockMvc.post("/api/auth/logout") {
            session = authenticatedSession
            with(csrf())
        }.andExpect {
            status { isNoContent() }
            match(unauthenticated())
        }

        assertTrue(authenticatedSession.isInvalid)
    }

    @Test
    fun `should logout unauthenticated user`() {
        mockMvc.post("/api/auth/logout") {
            with(csrf())
        }.andExpect {
            status { isNoContent() }
            match(unauthenticated())
        }
    }

    @Test
    fun `should reject logout without csrf token`() {
        val authenticatedSession = login()

        mockMvc.post("/api/auth/logout") {
            session = authenticatedSession
        }.andExpect {
            status { isForbidden() }
            match(authenticated().withUsername(email))
        }

        assertFalse(authenticatedSession.isInvalid)
    }

    @Test
    fun `should return profile using authenticated session`() {
        val authenticatedSession = login()

        mockMvc.get("/api/users/me") {
            session = authenticatedSession
        }.andExpect {
            status { isOk() }
            match(authenticated().withUsername(email))

            jsonPath("$.id") { isNotEmpty() }
            jsonPath("$.firstName") { value("Anna") }
            jsonPath("$.lastName") { value("Kowalska") }
            jsonPath("$.email") { value(email) }
            jsonPath("$.role") { value("RIDER") }
            jsonPath("$.version") { value(0) }
            jsonPath("$.passwordHash") { doesNotHaveJsonPath() }
        }
    }

    @Test
    fun `should reject profile request without authentication`() {
        mockMvc.get("/api/users/me")
            .andExpect {
                status { isUnauthorized() }
                match(unauthenticated())
            }
    }

    private fun login(): MockHttpSession {
        val result = mockMvc.post("/api/auth/login") {
            contentType = MediaType.APPLICATION_FORM_URLENCODED
            param("email", email)
            param("password", password)
            with(csrf())
        }.andExpect {
            status { isOk() }
            match(authenticated().withUsername(email))
        }.andReturn()

        return result.request.getSession(false) as MockHttpSession
    }
}