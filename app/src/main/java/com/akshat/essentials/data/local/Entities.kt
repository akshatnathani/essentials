package com.akshat.essentials.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lists")
data class ListEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String,
    val icon: String,
    val createdAt: Long,
    val sortOrder: Int,
)

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey val id: String,
    val listId: String,
    val title: String,
    val category: String,
    val confidence: Float,
    val fieldsJson: String,
    val screenshotPath: String?,
    val ocrText: String,
    val voiceTranscript: String?,
    val createdAt: Long,
    val status: String,
    val reminderId: String?,
)

@Entity(tableName = "captures")
data class CaptureEntity(
    @PrimaryKey val id: String,
    val itemId: String?,
    val rawScreenshotPath: String,
    val ocrText: String,
    val classifierResponseJson: String?,
    val createdAt: Long,
    val apiStatus: String,
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val itemId: String,
    val dueAt: Long,
    val status: String,
    val createdAt: Long,
)

@Entity(tableName = "corrections")
data class CorrectionEntity(
    @PrimaryKey val id: String,
    val itemId: String,
    val originalCategory: String,
    val correctedCategory: String,
    val correctedAt: Long,
)

