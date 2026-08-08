package com.example.firstactivity.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.firstactivity.models.ShoppingItem

@Dao
interface ShoppingListDao {
    @Query("SELECT * FROM shopping_list ORDER BY isChecked ASC, name ASC")
    fun getAllShoppingItems(): LiveData<List<ShoppingItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShoppingItem(item: ShoppingItem)

    @Update
    suspend fun updateShoppingItem(item: ShoppingItem)

    @Delete
    suspend fun deleteShoppingItem(item: ShoppingItem)

    @Query("DELETE FROM shopping_list WHERE isChecked = 1")
    suspend fun clearCheckedItems()
}