from datetime import datetime, timezone
from fastapi import FastAPI, HTTPException, Header
from pydantic import BaseModel, Field

app = FastAPI(title="TikTokVibe API", version="0.1.0")

class PostDraft(BaseModel):
    caption: str = Field(default="", max_length=2200)
    media_url: str = Field(min_length=1, max_length=2048)

@app.get("/health")
def health():
    return {"ok": True, "service": "tiktokvibe-api"}

@app.get("/time")
def server_time():
    return {"utc": datetime.now(timezone.utc).isoformat()}

@app.post("/posts/validate")
def validate_post(post: PostDraft, authorization: str | None = Header(default=None)):
    # Placeholder only: wire Firebase Admin token verification here before production.
    if not authorization or not authorization.startswith("Bearer "):
        raise HTTPException(status_code=401, detail="Firebase ID token required")
    raise HTTPException(status_code=501, detail="Configure Firebase Admin token verification before publishing")
