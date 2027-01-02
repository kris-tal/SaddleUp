package app.saddleup.stable.adapter.persistence

import app.saddleup.TestcontainersConfiguration
import app.saddleup.stable.application.port.StableRepository
import app.saddleup.stable.domain.Stable
import app.saddleup.user.api.UserId
import jakarta.persistence.EntityManager
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest
import org.springframework.context.annotation.Import

@DataJpaTest
@Import(
    TestcontainersConfiguration::class,
    JpaStableRepository::class
)
class JpaStableRepositoryIntegrationTest {

    @Autowired
    private lateinit var repository: StableRepository

    @Autowired
    private lateinit var entityManager: EntityManager

    @Test
    fun `should persist stable for owner`() {
        val ownerId = createOwner()
        val stable = Stable.create(ownerId)

        repository.save(stable)

        entityManager.flush()
        entityManager.clear()

        val savedStable = entityManager.find(
            Stable::class.java,
            stable.id
        )

        assertNotNull(savedStable)

        assertAll(
            { assertEquals(stable.id, savedStable.id) },
            { assertEquals(ownerId, savedStable.ownerId) },
            { assertFalse(savedStable.isDiscoverable) },
            { assertNotNull(savedStable.version) }
        )
    }

    private fun createOwner(): UserId {
        val ownerId = UserId.generate()

        entityManager.createNativeQuery(
            """
            INSERT INTO users (
                id, first_name, last_name, email,
                password_hash, role, status, version
            )
            VALUES (
                :id, 'Anna', 'Kowalska', 'owner@example.com',
                'hashed-password', 'STABLE_OWNER', 'ACTIVE', 0
            )
            """.trimIndent()
        )
            .setParameter("id", ownerId.value())
            .executeUpdate()

        return ownerId
    }
}