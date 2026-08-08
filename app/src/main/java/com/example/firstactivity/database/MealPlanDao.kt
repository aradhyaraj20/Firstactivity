package com.example.firstactivity.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.firstactivity.models.MealPlanEntry

@Dao
interface MealPlanDao {
    @Query("SELECT * FROM meal_plan WHERE date = :date")
    fun getMealPlanByDate(date: String): LiveData<List<MealPlanEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMealPlanEntry(entry: MealPlanEntry)

    @Delete
    suspend fun deleteMealPlanEntry(entry: MealPlanEntry)
}