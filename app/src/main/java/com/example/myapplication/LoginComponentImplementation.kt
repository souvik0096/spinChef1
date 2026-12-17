package com.example.myapplication

import android.view.View

class LoginComponentImplementation(
    private val nextView: View? = null
) : LoginComponent {

    override fun login(email: String, password: String): Boolean {
        return email.isNotEmpty() && password.isNotEmpty()
    }

    override fun testLogin(test: String, email: String, password: String): Boolean {
        if (test != "test") {
            return false
        }

        val isValid = email == "admin" && password == "pass" && login(email, password)
        if (isValid) {
            nextView?.visibility = View.VISIBLE
        }
        return isValid
    }
}