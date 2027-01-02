package app.saddleup.user.application

import app.saddleup.TestcontainersConfiguration
import app.saddleup.stable.application.port.StableRepository
import app.saddleup.user.domain.Role
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.context.bean.override.mockito.MockitoBean

@SpringBootTest
@Import(TestcontainersConfiguration::class)
class RegistrationRollbackIntegrationTest {

    @Autowired
    private lateinit var registrationService: RegistrationService

    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    @MockitoBean
    private lateinit var stableRepository: StableRepository

    @Test
    fun `should rollback owner registration when stable creation fails`() {
        val email = "rollback@example.com"

        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            email,
            null,
            "test-password-123",
            Role.STABLE_OWNER
        )

        doThrow(IllegalStateException("Stable persistence failed"))
            .`when`(stableRepository)
            .save(any())

        assertThrows(IllegalStateException::class.java) {
            registrationService.register(command)
        }

        verify(stableRepository).save(any())

        val userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE email = ?",
            Long::class.java,
            email
        )

        assertEquals(0L, userCount)
    }
}