package app.saddleup.user.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.NullAndEmptySource
import org.junit.jupiter.params.provider.ValueSource

class EmailAddressTest {

    @Test
    fun `should create a valid email address`() {
        val email = EmailAddress("anna@example.com")

        assertEquals("anna@example.com", email.value())
    }

    @Test
    fun `should normalize email address to lowercase`() {
        val email = EmailAddress("Anna@Example.COM")

        assertEquals("anna@example.com", email.value())
    }

    @Test
    fun `should remove surrounding whitespace`() {
        val email = EmailAddress(" anna@example.com ")

        assertEquals("anna@example.com", email.value())
    }

    @Test
    fun `should be equal when normalized values are equal`() {
        val first = EmailAddress("Anna@Example.COM")
        val second = EmailAddress("anna@example.com")

        assertEquals(first, second)
        assertEquals(first.hashCode(), second.hashCode())
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(
        strings = [
            " ",
            "annaexample.com",
            "anna@",
            "@example.com",
            "anna@example",
            "anna@@example.com",
            "anna kowalska@example.com"
        ]
    )
    fun `should reject invalid email address`(value: String?) {
        assertThrows(IllegalArgumentException::class.java) {
            EmailAddress(value)
        }
    }

    @Test
    fun `should reject email address longer than 254 characters`() {
        val value = "a".repeat(64) + "@" +
                "b".repeat(63) + "." +
                "c".repeat(63) + "." +
                "d".repeat(58) + ".com"

        assertEquals(255, value.length)

        assertThrows(IllegalArgumentException::class.java) {
            EmailAddress(value)
        }
    }

    @Test
    fun `should accept email address with exactly 254 characters`() {
        val value = "a".repeat(64) + "@" +
                "b".repeat(63) + "." +
                "c".repeat(63) + "." +
                "d".repeat(57) + ".com"

        assertEquals(254, value.length)
        assertEquals(value, EmailAddress(value).value())
    }
}