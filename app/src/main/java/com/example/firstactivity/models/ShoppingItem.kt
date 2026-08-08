package com.example.firstactivity.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_list")
data class ShoppingItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val name: String,
    val quantity: String,
    val isChecked: Boolean = false,
    val source: String // "auto" or "manual"
)