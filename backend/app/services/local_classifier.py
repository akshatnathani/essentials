from app.schemas.classify import ClassifyResponse

CATEGORIES = {
    "watchlist": ["movie", "series", "anime", "episode", "season", "netflix", "prime", "imdb"],
    "shopping": ["sale", "discount", "cart", "coupon", "delivery", "amazon", "flipkart", "price", "rs", "inr", "$"],
    "places": ["restaurant", "cafe", "rating", "reviews", "address", "maps", "open", "closed"],
    "reminders": ["exam", "deadline", "meeting", "due", "tomorrow", "today", "reminder"],
    "research": ["article", "paper", "docs", "definition", "tutorial", "stackoverflow", "thread"],
}


def classify_text(ocr_text: str) -> ClassifyResponse:
    normalized = ocr_text.lower()
    scores = {
        category: sum(1 for keyword in keywords if keyword in normalized)
        for category, keywords in CATEGORIES.items()
    }
    category, score = max(scores.items(), key=lambda item: item[1])
    confidence = 0.9 if score >= 3 else 0.75 if score == 2 else 0.55 if score == 1 else 0.2
    if confidence < 0.7:
        category = "inbox"
    title = next((line.strip() for line in ocr_text.splitlines() if 3 <= len(line.strip()) <= 80), "Untitled screenshot")
    return ClassifyResponse(category=category, title=title, confidence=confidence)
