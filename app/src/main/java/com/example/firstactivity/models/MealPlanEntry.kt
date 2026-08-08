package com.example.firstactivity.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meal_plan")
data class MealPlanEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val recipeId: Int,
    val date: String, // ISO date
    val mealSlot: String // Breakfast, Lunch, Dinner
)