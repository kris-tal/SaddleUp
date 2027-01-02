package app.saddleup.user.application

import app.saddleup.TestcontainersConfiguration
import app.saddleup.user.domain.Role
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate

@SpringBootTest
@Import(TestcontainersConfiguration::class)
class RegistrationIntegrationTest {

    @Autowired
    private lateinit var registrationService: RegistrationService

    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    @Test
    fun `should register rider without creating stable`() {
        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            "rider@example.com",
            null,
            "test-password-123",
            Role.RIDER
        )

        val userId = registrationService.register(command)

        val userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE id = ?",
            Long::class.java,
            userId.value()
        )

        val stableCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM stables WHERE owner_id = ?",
            Long::class.java,
            userId.value()
        )

        assertEquals(1L, userCount)
        assertEquals(0L, stableCount)
    }

    @Test
    fun `should register owner and create stable`() {
        val command = RegistrationCommand(
            "Anna",
            "Kowalska",
            "owner@example.com",
            null,
            "test-password-123",
            Role.STABLE_OWNER
        )

        val userId = registrationService.register(command)

        val userCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE id = ?",
            Long::class.java,
            userId.value()
        )

        val stableCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM stables WHERE owner_id = ?",
            Long::class.java,
            userId.value()
        )

        assertEquals(1L, userCount)
        assertEquals(1L, stableCount)
    }
}