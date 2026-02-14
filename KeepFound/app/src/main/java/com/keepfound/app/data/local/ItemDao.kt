package com.keepfound.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Query("SELECT * FROM items ORDER BY timestamp DESC")
    fun getAllItems(): Flow<List<ItemEntity>>

    @Query("SELECT * FROM items ORDER BY timestamp DESC LIMIT 1")
    fun getMostRecentItem(): Flow<ItemEntity?>

    @Query("SELECT * FROM items WHERE id = :id")
    suspend fun getItemById(id: Int): ItemEntity?

    @Insert
    suspend fun insertItem(item: ItemEntity)

    @Delete
    suspend fun deleteItem(item: ItemEntity)

    @Query("DELETE FROM items")
    suspend fun clearAllItems()
    
    @Query("SELECT * FROM items WHERE name LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%'")
    fun searchItems(query: String): Flow<List<ItemEntity>>
}
