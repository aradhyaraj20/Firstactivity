package com.example.firstactivity.utils

import com.example.firstactivity.database.RecipeRepository
import com.example.firstactivity.models.ShoppingItem

class ShoppingListGenerator(private val repository: RecipeRepository) {

    suspend fun generateFromMealPlan(userId: Int, recipeId: Int) {
        val ingredients = repository.getIngredientsByRecipeId(recipeId)
        ingredients.forEach { ingredient ->
            val shoppingItem = ShoppingItem(
                userId = userId,
                name = ingredient.name,
                quantity = ingredient.quantity,
                source = "auto"
            )
            repository.insertShoppingItem(shoppingItem)
        }
    }
}