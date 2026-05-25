package com.gaurav.ejyle_assessment.ui.customer_registration.state

data class CustomerFormUiState(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val city: String = "",

    val fullNameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val cityError: String? = null,

    val fullNameTouched: Boolean = false,
    val emailTouched: Boolean = false,
    val phoneTouched: Boolean = false,
    val cityTouched: Boolean = false,

    val isLoading: Boolean = false,
    val isSubmitEnabled: Boolean = false,

    val errorMessage: String? = null,
    val isSubmitted: Boolean = false
)
