package com.akshat.essentials.data.repository

import com.akshat.essentials.data.local.CaptureEntity
import com.akshat.essentials.data.local.EssentialsDao
import com.akshat.essentials.data.local.ItemEntity
import com.akshat.essentials.domain.classifier.RuleBasedClassifier
import java.util.UUID
import javax.inject.Inject

class ScreenshotRepository @Inject constructor(
    private val dao: EssentialsDao,
    private val classifier: RuleBasedClassifier,
) {
    suspend fun saveProcessedScreenshot(path: String, ocrText: String) {
        val now = System.currentTimeMillis()
        val result = classifier.classify(ocrText)
        val itemId = UUID.randomUUID().toString()
        dao.upsertItem(
            ItemEntity(
                id = itemId,
                listId = result.category,
                title = result.title,
                category = result.category,
                confidence = result.confidence,
                fieldsJson = result.fieldsJson,
                screenshotPath = path,
                ocrText = ocrText,
                voiceTranscript = null,
                createdAt = now,
                status = "active",
                reminderId = null,
            ),
        )
        dao.upsertCapture(
            CaptureEntity(
                id = UUID.randomUUID().toString(),
                itemId = itemId,
                rawScreenshotPath = path,
                ocrText = ocrText,
                classifierResponseJson = """{"category":"${result.category}","confidence":${result.confidence}}""",
                createdAt = now,
                apiStatus = "local",
            ),
        )
    }
}

