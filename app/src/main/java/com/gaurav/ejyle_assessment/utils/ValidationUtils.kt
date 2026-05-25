package com.gaurav.ejyle_assessment.utils

object ValidationUtils {

    fun validateFullName(value: String): String? {
        val name = value.trim()

        if (name.isEmpty()) return "Full name is required"
        if (name.length < 2) return "Full name must be at least 2 characters"
        if (!name.matches(Regex("^[A-Za-z ]+$"))) {
            return "Full name should contain only letters"
        }

        return null
    }

    fun validateEmail(value: String): String? {
        val email = value.trim()

        if (email.isEmpty()) return "Email address is required"
        if (!EMAIL_PATTERN.matches(email)) {
            return "Enter a valid email address"
        }

        return null
    }

    fun validatePhone(value: String): String? {
        val phone = value.trim()

        if (phone.isEmpty()) return "Phone number is required"
        if (!phone.matches(Regex("^\\d+$"))) {
            return "Phone number should contain digits only"
        }
        if (phone.length !in 7..15) {
            return "Phone number must be 7 to 15 digits"
        }

        return null
    }

    fun validateCity(value: String): String? {
        if (value.isBlank() || value == "Select a city") {
            return "Please select a city"
        }

        return null
    }

    private val EMAIL_PATTERN = Regex(
        pattern = "^[A-Za-z0-9+._%\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}$"
    )
}
