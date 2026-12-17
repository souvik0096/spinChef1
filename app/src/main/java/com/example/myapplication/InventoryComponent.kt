package com.example.myapplication

interface InventoryComponent {
    fun addProduct(productName: String): Boolean

    fun deleteProduct(position: Int): Boolean

    fun getProducts(): List<String>
}