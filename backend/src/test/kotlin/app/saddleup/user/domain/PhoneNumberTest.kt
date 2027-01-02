package app.saddleup.user.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.NullAndEmptySource
import org.junit.jupiter.params.provider.ValueSource

class PhoneNumberTest {

    @Test
    fun `should create a valid phone number`() {
        val phoneNumber = PhoneNumber("123456789")

        assertEquals("123456789", phoneNumber.value())
    }

    @Test
    fun `should be equal when values are equal`() {
        val first = PhoneNumber("123456789")
        val second = PhoneNumber("123456789")

        assertEquals(first, second)
        assertEquals(first.hashCode(), second.hashCode())
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(
        strings = [
            " ",
            "12345678",
            "1234567890",
            "12345678a",
            "+48123456789",
            "123 456 789",
            "123-456-789",
            " 123456789 ",
            "１２３４５６７８９"
        ]
    )
    fun `should reject invalid phone number`(value: String?) {
        assertThrows(IllegalArgumentException::class.java) {
            PhoneNumber(value)
        }
    }
}