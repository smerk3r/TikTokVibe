# Python backend prototype

Requires Python 3.11+. Install with `pip install -r requirements.txt`, then run `uvicorn app:app --reload` from this folder.

This API is a development scaffold, not production authentication. For production, verify Firebase ID tokens and authorize roles from trusted Firestore records. Never accept admin status from request JSON.
