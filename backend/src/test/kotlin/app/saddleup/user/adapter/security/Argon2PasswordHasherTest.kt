package app.saddleup.user.adapter.security

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder

class Argon2PasswordHasherTest {

    private val passwordHasher = Argon2PasswordHasher(
        Argon2PasswordEncoder(16, 32, 1, 19456, 2)
    )
    private val password = "test-password-123"

    @Test
    fun `should hash password using Argon2id`() {
        val hash = passwordHasher.hash(password)

        assertNotEquals(password, hash)
        assertTrue(hash.startsWith("\$argon2id\$"))
    }

    @Test
    fun `should match correct password`() {
        val hash = passwordHasher.hash(password)

        assertTrue(passwordHasher.matches(password, hash))
    }

    @Test
    fun `should not match incorrect password`() {
        val hash = passwordHasher.hash(password)

        assertFalse(passwordHasher.matches("incorrect-password", hash))
    }

    @Test
    fun `should generate different hashes for the same password`() {
        val firstHash = passwordHasher.hash(password)
        val secondHash = passwordHasher.hash(password)

        assertNotEquals(firstHash, secondHash)
        assertTrue(passwordHasher.matches(password, firstHash))
        assertTrue(passwordHasher.matches(password, secondHash))
    }
}