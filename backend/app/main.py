from fastapi import FastAPI

from app.routes.classify import router as classify_router

app = FastAPI(title="Essentials API", version="0.1.0")
app.include_router(classify_router)


@app.get("/health")
def health() -> dict[str, str]:
    return {"status": "ok"}

