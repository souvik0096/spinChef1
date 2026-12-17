package com.example.myapplication

import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout

class UiController {

    private var isLoginScreen = false

    private lateinit var mainScreenContainer: ConstraintLayout
    private lateinit var loginScreenContainer: ConstraintLayout


    // INITIALIZE UI
    fun initUi(
        mainContainer: ConstraintLayout,
        loginContainer: ConstraintLayout,
        goToLoginBtn: Button,
        emailInput: EditText,
        passwordInput: EditText,
        submitBtn: Button,
        backBtn: Button
    ) {

        mainScreenContainer = mainContainer
        loginScreenContainer = loginContainer

        goToLoginBtn.setOnClickListener {
            showLoginScreen()
        }

        submitBtn.setOnClickListener {

            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            val context = submitBtn.context

            // Get the component from ThisApplication (same pattern as prof's FirstFragment)
            val loginComponent = ThisApplication.instanceApplication.getLoginComponent()

            if (!loginComponent.login(email, password)) {

                Toast.makeText(
                    context,
                    "Please enter Email and Password",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    context,
                    "Login button clicked successfully!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        backBtn.setOnClickListener {
            showMainScreen()
        }

        showMainScreen()
    }


    // SHOW MAIN SCREEN
    fun showMainScreen() {

        isLoginScreen = false

        if (::mainScreenContainer.isInitialized) {
            mainScreenContainer.visibility = View.VISIBLE
        }

        if (::loginScreenContainer.isInitialized) {
            loginScreenContainer.visibility = View.GONE
        }
    }


    // SHOW LOGIN SCREEN
    fun showLoginScreen() {

        isLoginScreen = true

        if (::mainScreenContainer.isInitialized) {
            mainScreenContainer.visibility = View.GONE
        }

        if (::loginScreenContainer.isInitialized) {
            loginScreenContainer.visibility = View.VISIBLE
        }
    }


    // HANDLE ANDROID BACK BUTTON
    fun onBackPress(): Boolean {

        if (isLoginScreen) {
            showMainScreen()
            return true
        }

        return false
    }
}