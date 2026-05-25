package com.gaurav.ejyle_assessment.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidationUtilsTest {

    @Test
    fun `full name is valid when it has letters and spaces`() {
        val result = ValidationUtils.validateFullName("Gaurav Suyal")

        assertNull(result)
    }

    @Test
    fun `full name is invalid when it contains numbers or special characters`() {
        assertEquals(
            "Full name should contain only letters",
            ValidationUtils.validateFullName("Gaurav123")
        )
        assertEquals(
            "Full name should contain only letters",
            ValidationUtils.validateFullName("Gaurav@Suyal")
        )
    }

    @Test
    fun `full name is invalid when blank or shorter than two characters`() {
        assertEquals(
            "Full name is required",
            ValidationUtils.validateFullName("")
        )
        assertEquals(
            "Full name must be at least 2 characters",
            ValidationUtils.validateFullName("G")
        )
    }

    @Test
    fun `email is valid when it matches standard email format`() {
        val result = ValidationUtils.validateEmail("user@example.com")

        assertNull(result)
    }

    @Test
    fun `email is invalid when blank or badly formatted`() {
        assertEquals(
            "Email address is required",
            ValidationUtils.validateEmail("")
        )
        assertEquals(
            "Enter a valid email address",
            ValidationUtils.validateEmail("userexample.com")
        )
        assertEquals(
            "Enter a valid email address",
            ValidationUtils.validateEmail("user@example")
        )
    }

    @Test
    fun `phone is valid when it contains seven to fifteen digits`() {
        assertNull(ValidationUtils.validatePhone("1234567"))
        assertNull(ValidationUtils.validatePhone("123456789012345"))
    }

    @Test
    fun `phone is invalid when blank contains symbols or has wrong length`() {
        assertEquals(
            "Phone number is required",
            ValidationUtils.validatePhone("")
        )
        assertEquals(
            "Phone number should contain digits only",
            ValidationUtils.validatePhone("123-4567")
        )
        assertEquals(
            "Phone number must be 7 to 15 digits",
            ValidationUtils.validatePhone("123456")
        )
        assertEquals(
            "Phone number must be 7 to 15 digits",
            ValidationUtils.validatePhone("1234567890123456")
        )
    }

    @Test
    fun `city is valid only when placeholder is not selected`() {
        assertNull(ValidationUtils.validateCity("Dubai"))
        assertNull(ValidationUtils.validateCity("Abu Dhabi"))

        assertEquals(
            "Please select a city",
            ValidationUtils.validateCity("")
        )
        assertEquals(
            "Please select a city",
            ValidationUtils.validateCity(AppConstants.CITY_PLACEHOLDER)
        )
    }
}
