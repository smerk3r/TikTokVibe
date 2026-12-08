# TikTokVibe

TikTokVibe is an independent short-video social app prototype. It is not affiliated with TikTok and does not include TikTok's proprietary code.

## Languages and responsibilities

- **Java** — Android application shell and mobile UI.
- **C#** — Windows companion application.
- **C++** — portable native media/core utilities.
- **Python** — backend API prototype and Firebase Admin integration point.

The four languages are not four copies of the same app: each has a defined platform or service responsibility.

## Planned product features

- Google and email/password sign-in, nickname and unique @username.
- Classic-style feed and Vibe Feed, video publishing, profiles, likes, comments, follows, search and chats.
- Firebase Authentication, Firestore and Firebase Storage.
- Theme editor with presets and custom colors; per-chat wallpapers.
- Relative post timestamps, region preference, Russian and English UI.
- DevVibe, admin, tester and HELP badges.
- Server-validated admin tools, reports, warnings, announcements and audit log.

## Repository layout

- `android/` — Java Android starter.
- `windows/` — C# Windows companion starter.
- `native/` — C++ core library.
- `backend/` — Python API starter.
- `firebase/` — Firestore rules template.
- `.github/workflows/` — separate build and test workflows.

## Local development

See each folder's README. Firebase credentials are intentionally not committed. Configure Firebase project files and secrets locally or in GitHub Actions secrets before enabling real authentication, uploads or messaging.

## Status

This commit creates a multi-language foundation, not a finished production social network. Real user accounts, video hosting, moderation, privacy controls, and security rules require Firebase project configuration and deployment.
