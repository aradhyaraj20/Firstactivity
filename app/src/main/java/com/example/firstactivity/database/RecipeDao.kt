package com.example.firstactivity.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.firstactivity.models.Recipe

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipes ORDER BY title ASC")
    fun getAllRecipes(): LiveData<List<Recipe>>

    @Query("SELECT * FROM recipes WHERE isFavorite = 1")
    fun getFavoriteRecipes(): LiveData<List<Recipe>>

    @Query("SELECT * FROM recipes WHERE category = :category")
    fun getRecipesByCategory(category: String): LiveData<List<Recipe>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: Recipe): Long

    @Update
    suspend fun updateRecipe(recipe: Recipe)

    @Delete
    suspend fun deleteRecipe(recipe: Recipe)

    @Query("SELECT * FROM recipes WHERE id = :id")
    fun getRecipeById(id: Int): LiveData<Recipe>

    @Query("SELECT * FROM recipes WHERE id = :id")
    suspend fun getRecipeByIdAsync(id: Int): Recipe?

    @Query("SELECT * FROM recipes WHERE id IN (:ids)")
    fun getRecipesByIds(ids: List<Int>): LiveData<List<Recipe>>

    @Query("SELECT * FROM ingredients WHERE recipeId = :recipeId")
    suspend fun getIngredientsByRecipeId(recipeId: Int): List<com.example.firstactivity.models.Ingredient>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredient(ingredient: com.example.firstactivity.models.Ingredient)
}


