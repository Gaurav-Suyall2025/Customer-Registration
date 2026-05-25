package com.gaurav.ejyle_assessment.data.model.request

data class CustomerRegistrationRequest(
    val name: String,
    val email: String,
    val phone: String,
    val city: String
)