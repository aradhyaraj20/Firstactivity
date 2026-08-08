package com.example.firstactivity.viewmodels

import android.app.Application
import androidx.lifecycle.*
import com.example.firstactivity.database.AppDatabase
import com.example.firstactivity.database.RecipeRepository
import com.example.firstactivity.models.Recipe
import com.example.firstactivity.models.MealPlanEntry
import com.example.firstactivity.models.ShoppingItem
import com.example.firstactivity.models.User
import com.example.firstactivity.utils.ShoppingListGenerator
import kotlinx.coroutines.launch

class RecipeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: RecipeRepository
    private val shoppingListGenerator: ShoppingListGenerator
    val allRecipes: LiveData<List<Recipe>>
    val favoriteRecipes: LiveData<List<Recipe>>
    val shoppingItems: LiveData<List<ShoppingItem>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = RecipeRepository(db.recipeDao(), db.mealPlanDao(), db.shoppingListDao(), db.userDao())
        shoppingListGenerator = ShoppingListGenerator(repository)
        allRecipes = repository.allRecipes
        favoriteRecipes = repository.favoriteRecipes
        shoppingItems = repository.shoppingItems
    }

    // Auth
    suspend fun registerUser(user: User): Long = repository.insertUser(user)
    suspend fun loginUser(email: String): User? = repository.getUserByEmail(email)

    // Recipe Operations
    suspend fun insertRecipeSync(recipe: Recipe): Long = repository.insertRecipe(recipe)

    fun insertRecipe(recipe: Recipe) = viewModelScope.launch {
        repository.insertRecipe(recipe)
    }

    fun updateRecipe(recipe: Recipe) = viewModelScope.launch {
        repository.updateRecipe(recipe)
    }

    fun deleteRecipe(recipe: Recipe) = viewModelScope.launch {
        repository.deleteRecipe(recipe)
    }

    fun toggleFavorite(recipe: Recipe) = viewModelScope.launch {
        repository.updateRecipe(recipe.copy(isFavorite = !recipe.isFavorite))
    }

    fun getRecipeById(id: Int): LiveData<Recipe> = repository.getRecipeById(id)
    fun getRecipesByIds(ids: List<Int>): LiveData<List<Recipe>> = repository.getRecipesByIds(ids)

    suspend fun insertIngredient(ingredient: com.example.firstactivity.models.Ingredient) {
        repository.insertIngredient(ingredient)
    }

    // Meal Plan Operations
    fun addMealToPlan(recipeId: Int, date: String, slot: String, userId: Int) = viewModelScope.launch {
        repository.insertMealPlanEntry(MealPlanEntry(recipeId = recipeId, date = date, mealSlot = slot, userId = userId))
        shoppingListGenerator.generateFromMealPlan(userId, recipeId)
    }

    fun getMealPlanByDate(date: String): LiveData<List<MealPlanEntry>> = repository.getMealPlanByDate(date)

    // Shopping List Operations
    fun addShoppingItem(item: ShoppingItem) = viewModelScope.launch {
        repository.insertShoppingItem(item)
    }

    fun updateShoppingItem(item: ShoppingItem) = viewModelScope.launch {
        repository.updateShoppingItem(item)
    }

    fun clearCheckedItems() = viewModelScope.launch {
        repository.clearCheckedItems()
    }
}