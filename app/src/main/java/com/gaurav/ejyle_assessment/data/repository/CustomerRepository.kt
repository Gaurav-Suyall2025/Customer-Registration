package com.gaurav.ejyle_assessment.data.repository

import com.gaurav.ejyle_assessment.data.model.request.CustomerRegistrationRequest
import com.gaurav.ejyle_assessment.data.model.response.CustomerRegistrationResponse
import com.gaurav.ejyle_assessment.data.remote.CustomerApiService
import retrofit2.Response

class CustomerRepository(
    private val apiService: CustomerApiService
) {
    suspend fun createCustomer(
        request: CustomerRegistrationRequest
    ): Response<CustomerRegistrationResponse> {
        return apiService.createCustomer(request)
    }
}
