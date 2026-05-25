package com.gaurav.ejyle_assessment.ui.customer_registration.views

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.gaurav.ejyle_assessment.R
import com.gaurav.ejyle_assessment.databinding.FragmentCustomerRegistrationBinding
import com.gaurav.ejyle_assessment.ui.customer_registration.state.CustomerFormUiState
import com.gaurav.ejyle_assessment.ui.customer_registration.viewmodel.CustomerRegistrationViewModel
import com.gaurav.ejyle_assessment.utils.AppConstants
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch


class CustomerRegistrationFragment : Fragment(R.layout.fragment_customer_registration) {

    private var _binding: FragmentCustomerRegistrationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CustomerRegistrationViewModel by viewModels()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentCustomerRegistrationBinding.bind(view)

        setupToolbar()
        setupCitySpinner()
        setupInputListeners()
        setupSubmitButton()
        observeFormResetResult()
        observeUiState()
    }

    private fun setupToolbar() {
        binding.toolbar.title = getString(R.string.customer_form_title)
    }

    private fun setupCitySpinner() {
        val cities = resources.getStringArray(R.array.city_options)
            .filterNot { it == AppConstants.CITY_PLACEHOLDER }

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            cities
        )

        binding.autoCompleteCity.setAdapter(adapter)
        binding.autoCompleteCity.threshold = 0
        binding.autoCompleteCity.setOnClickListener {
            binding.autoCompleteCity.showDropDown()
        }
        binding.autoCompleteCity.setOnItemClickListener { parent, _, position, _ ->
            viewModel.onCitySelected(parent.getItemAtPosition(position).toString())
        }
    }

    private fun setupInputListeners() {
        binding.editTextFullName.doAfterTextChanged { editable ->
            viewModel.onFullNameChanged(editable?.toString().orEmpty())
        }

        binding.editTextEmail.doAfterTextChanged { editable ->
            viewModel.onEmailChanged(editable?.toString().orEmpty())
        }

        binding.editTextPhone.doAfterTextChanged { editable ->
            viewModel.onPhoneChanged(editable?.toString().orEmpty())
        }
    }

    private fun setupSubmitButton() {
        binding.buttonSubmit.setOnClickListener {
            viewModel.submitCustomer()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderState(state)
                }
            }
        }
    }

    private fun observeFormResetResult() {
        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle

        savedStateHandle
            ?.getLiveData<Boolean>(RESET_FORM_RESULT_KEY)
            ?.observe(viewLifecycleOwner) { shouldReset ->
                if (shouldReset) {
                    clearFormFields()
                    viewModel.resetForm()
                    savedStateHandle.remove<Boolean>(RESET_FORM_RESULT_KEY)
                }
            }
    }

    private fun renderState(state: CustomerFormUiState) {
        binding.inputLayoutFullName.error = state.fullNameError
        binding.inputLayoutEmail.error = state.emailError
        binding.inputLayoutPhone.error = state.phoneError
        binding.inputLayoutCity.error = state.cityError

        binding.progressBar.isVisible = state.isLoading
        binding.editTextFullName.isEnabled = !state.isLoading
        binding.editTextEmail.isEnabled = !state.isLoading
        binding.editTextPhone.isEnabled = !state.isLoading
        binding.autoCompleteCity.isEnabled = !state.isLoading

        binding.buttonSubmit.isEnabled = state.isSubmitEnabled && !state.isLoading

        if (state.isLoading) {
            binding.buttonSubmit.text = getString(R.string.submitting)
        } else {
            binding.buttonSubmit.text = getString(R.string.submit)
        }

        state.errorMessage?.let { message ->
            Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
            viewModel.clearErrorMessage()
        }

        if (state.isSubmitted) {
            navigateToSuccess(state)
            viewModel.resetSubmissionState()
        }
    }

    private fun navigateToSuccess(state: CustomerFormUiState) {
        val action = CustomerRegistrationFragmentDirections.actionCustomerFormFragmentToSuccessFragment(
            name = state.fullName.trim(),
            email = state.email.trim(),
            phone = state.phone.trim(),
            city = state.city.trim()
        )
        findNavController().navigate(action)
    }

    private fun clearFormFields() {
        binding.editTextFullName.text = null
        binding.editTextEmail.text = null
        binding.editTextPhone.text = null
        binding.autoCompleteCity.text = null
        binding.inputLayoutFullName.error = null
        binding.inputLayoutEmail.error = null
        binding.inputLayoutPhone.error = null
        binding.inputLayoutCity.error = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val RESET_FORM_RESULT_KEY = "reset_form_result"
    }
}
