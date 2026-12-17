package com.example.myapplication

interface LoginComponent {
    fun login(email: String, password: String): Boolean
    fun testLogin(test: String, email: String, password: String): Boolean
}