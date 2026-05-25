package com.gaurav.ejyle_assessment.data.remote

import com.gaurav.ejyle_assessment.data.model.request.CustomerRegistrationRequest
import com.gaurav.ejyle_assessment.data.model.response.CustomerRegistrationResponse
import com.gaurav.ejyle_assessment.utils.ApiEndPoints
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface CustomerApiService {

    @POST(ApiEndPoints.registerCustomer)
    suspend fun createCustomer(
        @Body request: CustomerRegistrationRequest
    ): Response<CustomerRegistrationResponse>
}