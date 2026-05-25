package com.gaurav.ejyle_assessment.ui.customer_registration.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gaurav.ejyle_assessment.CustomerRegistrationApp
import com.gaurav.ejyle_assessment.data.model.request.CustomerRegistrationRequest
import com.gaurav.ejyle_assessment.data.repository.CustomerRepository
import com.gaurav.ejyle_assessment.ui.customer_registration.state.CustomerFormUiState
import com.gaurav.ejyle_assessment.utils.ValidationUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class CustomerRegistrationViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: CustomerRepository =
        (application as CustomerRegistrationApp).appContainer.customerRepository

    private val _uiState = MutableStateFlow(CustomerFormUiState())
    val uiState: StateFlow<CustomerFormUiState> = _uiState.asStateFlow()

    fun onFullNameChanged(value: String) {
        _uiState.update {
            it.copy(
                fullName = value,
                fullNameTouched = it.fullNameTouched || it.fullName != value,
                isSubmitted = false,
                errorMessage = null
            )
        }
        validateForm()
    }

    fun onEmailChanged(value: String) {
        _uiState.update {
            it.copy(
                email = value,
                emailTouched = it.emailTouched || it.email != value,
                isSubmitted = false,
                errorMessage = null
            )
        }
        validateForm()
    }

    fun onPhoneChanged(value: String) {
        _uiState.update {
            it.copy(
                phone = value,
                phoneTouched = it.phoneTouched || it.phone != value,
                isSubmitted = false,
                errorMessage = null
            )
        }
        validateForm()
    }

    fun onCitySelected(value: String) {
        _uiState.update {
            it.copy(
                city = value,
                cityTouched = true,
                isSubmitted = false,
                errorMessage = null
            )
        }
        validateForm()
    }

    fun submitCustomer() {
        _uiState.update {
            it.copy(
                fullNameTouched = true,
                emailTouched = true,
                phoneTouched = true,
                cityTouched = true
            )
        }
        validateForm()

        val currentState = _uiState.value

        if (!currentState.isSubmitEnabled || currentState.isLoading) {
            return
        }

        val request = CustomerRegistrationRequest(
            name = currentState.fullName.trim(),
            email = currentState.email.trim(),
            phone = currentState.phone.trim(),
            city = currentState.city.trim()
        )

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                    isSubmitted = false
                )
            }

            try {
                val response = repository.createCustomer(request)

                if (response.code() == 200 || response.code() == 201) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSubmitted = true
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = SUBMISSION_FAILED_MESSAGE
                        )
                    }
                }
            } catch (exception: IOException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = NETWORK_ERROR_MESSAGE
                    )
                }
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.localizedMessage
                            ?: UNKNOWN_ERROR_MESSAGE
                    )
                }
            }
        }
    }

    fun clearErrorMessage() {
        _uiState.update {
            it.copy(errorMessage = null)
        }
    }

    fun resetSubmissionState() {
        _uiState.update {
            it.copy(isSubmitted = false)
        }
    }

    fun resetForm() {
        _uiState.value = CustomerFormUiState()
    }

    private fun validateForm() {
        val state = _uiState.value

        val fullNameError = ValidationUtils.validateFullName(state.fullName)
        val emailError = ValidationUtils.validateEmail(state.email)
        val phoneError = ValidationUtils.validatePhone(state.phone)
        val cityError = ValidationUtils.validateCity(state.city)

        val isValid = fullNameError == null &&
                emailError == null &&
                phoneError == null &&
                cityError == null

        _uiState.update {
            it.copy(
                fullNameError = fullNameError.takeIf { state.fullNameTouched },
                emailError = emailError.takeIf { state.emailTouched },
                phoneError = phoneError.takeIf { state.phoneTouched },
                cityError = cityError.takeIf { state.cityTouched },
                isSubmitEnabled = isValid
            )
        }
    }

    private companion object {
        const val SUBMISSION_FAILED_MESSAGE = "Unable to submit details. Please try again."
        const val NETWORK_ERROR_MESSAGE = "Please check your internet connection."
        const val UNKNOWN_ERROR_MESSAGE = "Something went wrong."
    }
}
