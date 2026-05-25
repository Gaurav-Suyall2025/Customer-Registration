package com.gaurav.ejyle_assessment.ui.success

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.gaurav.ejyle_assessment.R
import com.gaurav.ejyle_assessment.databinding.FragmentSuccessBinding

class SuccessFragment : Fragment(R.layout.fragment_success) {

    private var _binding: FragmentSuccessBinding? = null
    private val binding get() = _binding!!

    private var fullName: String = ""
    private var email: String = ""
    private var phone: String = ""
    private var city: String = ""
    private val args: SuccessFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentSuccessBinding.bind(view)

        readArguments()
        setupToolbar()
        bindCustomerDetails()
        setupDoneButton()
        setupSystemBack()
    }

    private fun readArguments() {
        fullName = args.name
        email = args.email
        phone = args.phone
        city = args.city
    }

    private fun setupToolbar() {
        binding.toolbar.title = getString(R.string.success_title)
        binding.toolbar.setNavigationOnClickListener {
            finishSuccessFlow()
        }
    }

    private fun bindCustomerDetails() {
        binding.textNameValue.text = fullName
        binding.textEmailValue.text = email
        binding.textPhoneValue.text = phone
        binding.textCityValue.text = city
    }

    private fun setupDoneButton() {
        binding.buttonDone.setOnClickListener {
            finishSuccessFlow()
        }
    }

    private fun setupSystemBack() {
        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    finishSuccessFlow()
                }
            }
        )
    }

    private fun finishSuccessFlow() {
        findNavController().previousBackStackEntry
            ?.savedStateHandle
            ?.set(RESET_FORM_RESULT_KEY, true)
        findNavController().popBackStack(R.id.customerFormFragment, false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val RESET_FORM_RESULT_KEY = "reset_form_result"
    }
}
