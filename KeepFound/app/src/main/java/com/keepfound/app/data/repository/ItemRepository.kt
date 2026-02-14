package com.keepfound.app.data.repository

import com.keepfound.app.data.local.ItemDao
import com.keepfound.app.data.local.ItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ItemRepository @Inject constructor(private val itemDao: ItemDao) {

    fun getAllItems(): Flow<List<ItemEntity>> = itemDao.getAllItems()

    fun getMostRecentItem(): Flow<ItemEntity?> = itemDao.getMostRecentItem()

    suspend fun getItemById(id: Int): ItemEntity? = itemDao.getItemById(id)

    suspend fun saveItem(item: ItemEntity) = itemDao.insertItem(item)

    suspend fun deleteItem(item: ItemEntity) = itemDao.deleteItem(item)

    suspend fun clearAllData() = itemDao.clearAllItems()
    
    fun searchItems(query: String): Flow<List<ItemEntity>> = itemDao.searchItems(query)
}
