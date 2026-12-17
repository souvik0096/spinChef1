
package com.example.myapplication

class InventoryComponentImplementation : InventoryComponent {

    private val products = ArrayList<String>()

    override fun addProduct(productName: String): Boolean {

        if (productName.isBlank()) {
            return false
        }

        products.add(productName)
        return true
    }

    override fun deleteProduct(position: Int): Boolean {

        if (position < 0 || position >= products.size) {
            return false
        }

        products.removeAt(position)
        return true
    }

    override fun getProducts(): List<String> {

        return products.toList()
    }
}
