package com.keepfound.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.keepfound.app.data.local.ItemEntity
import com.keepfound.app.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KeepFoundViewModel @Inject constructor(
    private val repository: ItemRepository
) : ViewModel() {

    private val _allItems = MutableStateFlow<List<ItemEntity>>(emptyList())
    val allItems: StateFlow<List<ItemEntity>> = _allItems.asStateFlow()

    private val _recentItem = MutableStateFlow<ItemEntity?>(null)
    val recentItem: StateFlow<ItemEntity?> = _recentItem.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllItems().collect {
                _allItems.value = it
            }
        }
        viewModelScope.launch {
            repository.getMostRecentItem().collect {
                _recentItem.value = it
            }
        }
    }

    fun saveItem(name: String, location: String, photoPath: String?, voiceNotePath: String?) {
        viewModelScope.launch {
            val item = ItemEntity(
                name = name,
                location = location,
                photoPath = photoPath,
                voiceNotePath = voiceNotePath
            )
            repository.saveItem(item)
        }
    }

    fun deleteItem(item: ItemEntity) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }

    fun clearAllData() {
        viewModelScope.launch {
            repository.clearAllData()
        }
    }
}
