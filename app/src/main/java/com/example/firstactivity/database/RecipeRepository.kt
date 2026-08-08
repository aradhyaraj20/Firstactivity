package com.example.firstactivity.database

import androidx.lifecycle.LiveData
import com.example.firstactivity.models.Recipe
import com.example.firstactivity.models.MealPlanEntry
import com.example.firstactivity.models.ShoppingItem
import com.example.firstactivity.models.User

class RecipeRepository(
    private val recipeDao: RecipeDao,
    private val mealPlanDao: MealPlanDao,
    private val shoppingListDao: ShoppingListDao,
    private val userDao: UserDao
) {
    val allRecipes: LiveData<List<Recipe>> = recipeDao.getAllRecipes()
    val favoriteRecipes: LiveData<List<Recipe>> = recipeDao.getFavoriteRecipes()
    val shoppingItems: LiveData<List<ShoppingItem>> = shoppingListDao.getAllShoppingItems()

    // User operations
    suspend fun insertUser(user: User): Long = userDao.insertUser(user)
    suspend fun getUserByEmail(email: String): User? = userDao.getUserByEmail(email)
    suspend fun getUserById(id: Int): User? = userDao.getUserById(id)

    suspend fun insertRecipe(recipe: Recipe): Long = recipeDao.insertRecipe(recipe)
    suspend fun updateRecipe(recipe: Recipe) = recipeDao.updateRecipe(recipe)
    suspend fun deleteRecipe(recipe: Recipe) = recipeDao.deleteRecipe(recipe)
    fun getRecipeById(id: Int): LiveData<Recipe> = recipeDao.getRecipeById(id)
    fun getRecipesByIds(ids: List<Int>): LiveData<List<Recipe>> = recipeDao.getRecipesByIds(ids)
    suspend fun getRecipeByIdAsync(id: Int): Recipe? = recipeDao.getRecipeByIdAsync(id)
    suspend fun getIngredientsByRecipeId(recipeId: Int) = recipeDao.getIngredientsByRecipeId(recipeId)

    suspend fun insertMealPlanEntry(entry: MealPlanEntry) = mealPlanDao.insertMealPlanEntry(entry)
    fun getMealPlanByDate(date: String): LiveData<List<MealPlanEntry>> = mealPlanDao.getMealPlanByDate(date)

    suspend fun insertShoppingItem(item: ShoppingItem) = shoppingListDao.insertShoppingItem(item)
    suspend fun updateShoppingItem(item: ShoppingItem) = shoppingListDao.updateShoppingItem(item)
    suspend fun deleteShoppingItem(item: ShoppingItem) = shoppingListDao.deleteShoppingItem(item)
    suspend fun clearCheckedItems() = shoppingListDao.clearCheckedItems()
    suspend fun insertIngredient(ingredient: com.example.firstactivity.models.Ingredient) = recipeDao.insertIngredient(ingredient)
}
