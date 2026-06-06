package com.akshat.essentials.domain.classifier

data class Classification(
    val category: String,
    val title: String,
    val confidence: Float,
    val fieldsJson: String = "{}",
)

