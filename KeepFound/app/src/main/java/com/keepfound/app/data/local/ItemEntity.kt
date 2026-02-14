package com.keepfound.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val location: String,
    val photoPath: String? = null,
    val voiceNotePath: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
