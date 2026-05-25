package com.gaurav.ejyle_assessment

import android.app.Application
import com.gaurav.ejyle_assessment.di.NetworkModule

class CustomerRegistrationApp : Application() {

    lateinit var appContainer: NetworkModule
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = NetworkModule()
    }
}
