package com.akshat.essentials.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        ListEntity::class,
        ItemEntity::class,
        CaptureEntity::class,
        ReminderEntity::class,
        CorrectionEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class EssentialsDatabase : RoomDatabase() {
    abstract fun essentialsDao(): EssentialsDao
}
