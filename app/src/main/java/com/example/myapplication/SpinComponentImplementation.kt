
package com.example.myapplication

class SpinComponentImplementation : SpinComponent {

    override fun spin(category: String): String? {

        val recipes = when (category.uppercase()) {

            "BREAKFAST" -> listOf(
                "Pancakes",
                "Omelette",
                "French Toast"
            )

            "LUNCH" -> listOf(
                "Chicken Salad",
                "Pasta",
                "Sandwich"
            )

            "DINNER" -> listOf(
                "Grilled Chicken",
                "Pizza",
                "Rice and Vegetables"
            )

            else -> emptyList()
        }

        return recipes.randomOrNull()
    }
}
