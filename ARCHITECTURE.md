# TikTokVibe architecture

## Platform split

1. Android client: Java + Android SDK; handles navigation, feed presentation, profile and messaging UI.
2. Windows companion: C#/.NET; desktop shell and companion features.
3. Native core: C++20 library for portable media metadata and timestamp helpers. It does not decode or redistribute third-party platform content.
4. Backend: Python API prototype. Production authorization must be enforced by trusted server code and Firebase Security Rules, never by hiding buttons in a client.

## Firebase services

- Firebase Authentication: Google and email/password providers.
- Cloud Firestore: profiles, posts, likes, comments, follows, chats and moderation records.
- Cloud Storage: user-uploaded media and chat wallpapers.
- Cloud Functions or a trusted backend: role assignment, report processing and audit logging.

## Suggested collections

- users/{uid}
- posts/{postId}
- posts/{postId}/comments/{commentId}
- posts/{postId}/likes/{uid}
- follows/{uid}/following/{targetUid}
- chats/{chatId}/messages/{messageId}
- moderationReports/{reportId}
- auditLogs/{eventId}

Never store passwords directly. Use Firebase Authentication. Never trust a role or uid supplied by an untrusted client.
