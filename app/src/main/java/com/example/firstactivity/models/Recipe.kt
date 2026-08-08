package com.example.firstactivity.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class Recipe(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val imageUri: String? = null,
    val category: String,
    val cuisine: String,
    val cookTimeMins: Int,
    val servings: Int,
    val isUserAdded: Boolean = false,
    val userId: Int? = null,
    val isFavorite: Boolean = false
)