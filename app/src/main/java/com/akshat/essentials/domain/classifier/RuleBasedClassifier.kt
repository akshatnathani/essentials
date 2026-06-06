package com.akshat.essentials.domain.classifier

import javax.inject.Inject

class RuleBasedClassifier @Inject constructor() {
    private val categories = mapOf(
        "watchlist" to listOf("movie", "series", "anime", "episode", "season", "netflix", "prime", "imdb"),
        "shopping" to listOf("sale", "discount", "cart", "coupon", "delivery", "amazon", "flipkart", "price", "rs", "inr", "$"),
        "places" to listOf("restaurant", "cafe", "rating", "reviews", "address", "maps", "open", "closed"),
        "reminders" to listOf("exam", "deadline", "meeting", "due", "tomorrow", "today", "reminder"),
        "research" to listOf("article", "paper", "docs", "definition", "tutorial", "stackoverflow", "thread"),
    )

    fun classify(ocrText: String): Classification {
        val normalized = ocrText.lowercase()
        val scores = categories.mapValues { (_, keywords) ->
            keywords.count { keyword -> normalized.contains(keyword) }
        }
        val best = scores.maxByOrNull { it.value }
        val category = best?.key ?: "inbox"
        val score = best?.value ?: 0
        val confidence = when {
            score >= 3 -> 0.9f
            score == 2 -> 0.75f
            score == 1 -> 0.55f
            else -> 0.2f
        }
        return Classification(
            category = if (confidence >= 0.7f) category else "inbox",
            title = inferTitle(ocrText),
            confidence = confidence,
        )
    }

    private fun inferTitle(ocrText: String): String {
        return ocrText
            .lineSequence()
            .map { it.trim() }
            .firstOrNull { it.length in 3..80 }
            ?: "Untitled screenshot"
    }
}
