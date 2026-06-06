from pydantic import BaseModel


class ClassifyRequest(BaseModel):
    ocr_text: str


class ClassifyResponse(BaseModel):
    category: str
    title: str
    confidence: float
    fields: dict[str, str] = {}
    reminder_dt: str | None = None

