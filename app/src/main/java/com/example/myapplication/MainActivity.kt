package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback

class MainActivity : ComponentActivity() {

    // UI logic now lives in UiController (not in ThisApplication)
    private val uiController = UiController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        uiController.initUi(
            findViewById(R.id.mainScreenContainer),
            findViewById(R.id.loginScreenContainer),
            findViewById(R.id.btnGoToLogin),
            findViewById(R.id.etEmail),
            findViewById(R.id.etPassword),
            findViewById(R.id.btnLoginSubmit),
            findViewById(R.id.btnBackFromLogin)
        )

        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (!uiController.onBackPress()) {
                        finish()
                    }
                }
            }
        )
    }
}