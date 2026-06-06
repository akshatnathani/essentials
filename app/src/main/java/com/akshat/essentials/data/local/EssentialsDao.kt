package com.akshat.essentials.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EssentialsDao {
    @Query("SELECT * FROM lists ORDER BY sortOrder ASC")
    fun observeLists(): Flow<List<ListEntity>>

    @Query("SELECT * FROM items WHERE status = 'active' ORDER BY createdAt DESC LIMIT 20")
    fun observeRecentItems(): Flow<List<ItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertList(entity: ListEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertItem(entity: ItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCapture(entity: CaptureEntity)
}

