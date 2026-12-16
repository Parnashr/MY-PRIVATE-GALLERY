# MY PRIVATE GALLERY — Private Backend Foundation

## Verified project status (17 December 2026)

This is an implementation in progress, not a finished gallery service.

- Supabase project `my-private-photo-vault` (`haqbwxsrgnentmihtitq`) is active and healthy.
- The `gallery_media` table exists, has RLS enabled, and currently contains zero rows.
- The private Storage bucket `my-private-gallery` exists. The website code is configured to use it.
- The website `index.html` contains Supabase email/password sign-up and sign-in, owner-filtered gallery listing, private signed-URL viewing, and upload/metadata insertion code. This code has not yet been end-to-end tested with real accounts.
- The Android project currently builds a branded starter screen only. It does not yet implement authentication, cloud upload, gallery browsing, or editing.
- GitHub Actions Android debug APK build and artifact upload completed successfully. This confirms compilation of the starter app only; it is not a production-ready gallery APK.
- Email confirmation delivery is not configured with a custom SMTP provider. Do not assume new users can complete email-confirmed signup until SMTP is configured and tested.
- No two-account isolation test has been completed. Do not upload personal photos or videos until this is verified.
- TeraBox is not connected to this app or website. Direct integration requires official developer approval and credentials; never use unofficial/private APIs or put secrets in client code.

## Security inspection

- The Supabase security checks returned no current security warnings.
- `gallery_media` has authenticated-user SELECT, INSERT, UPDATE, and DELETE policies tied to `auth.uid()`.
- `my-private-gallery` is a private bucket. Its Storage policies restrict each authenticated user to objects whose first folder is that user's auth UUID.
- An older private bucket named `private-gallery` and four similarly scoped policies also exist. The current website code targets `my-private-gallery`. The older bucket/policies have not been removed; do not delete them without a separate dependency review.
- Both buckets are private. The old bucket has a 50 MiB size limit; the active `my-private-gallery` bucket currently has no bucket-level size limit. The website code itself currently applies a 50 MiB upload guard.
- The project database currently shows no gallery metadata rows.

## Security rules

- Never store photos, videos, passwords, OTPs, API secret keys, or private tokens in this public GitHub repository.
- Never upload private media to GitHub Pages.
- Every media object must remain private and owned by one authenticated user.
- Use short-lived signed download links only after authenticated ownership checks.
- Enforce per-user authorization in database and Storage policies, not only in the UI.
- Keep original phone files unchanged. Editing must create a separate copy; cloud operations must never silently delete local originals.
- Never report a backup as complete until the server confirms it.
- Do not expose service-role/admin keys in browser or Android code. Keep privileged credentials in a trusted server-side secret store.
- Do not collect or share OTPs. OTP delivery may incur provider charges.

## Remaining implementation and test gates

1. Configure a supported SMTP sender for email confirmation, or choose another safe email-auth flow that does not bypass confirmation. No SMTP credentials are currently available.
2. Complete website signup, confirmation, login, logout, password recovery, upload, listing, and download tests using dummy files.
3. Create two separate test accounts and prove that each cannot list, read, update, or delete the other account's records or objects.
4. Review and consolidate the legacy `private-gallery` bucket/policies only after confirming no live dependency.
5. Implement Android authentication and secure session handling, then private upload and gallery browsing; build and test on an Android device.
6. Add upload queue, progress, pause/resume/retry, Wi-Fi/mobile-data controls, albums, favorites, and quota reporting.
7. Implement editing/makeup/video editing as separate-copy workflows.
8. Evaluate official TeraBox developer integration only after approval and credentials are obtained. Keep all secrets server-side. Do not promise 250 GB or unlimited free storage.

## Storage and cost reality

A free backend plan cannot be assumed to provide 250 GB of private cloud storage. Free quotas, bandwidth, SMTP, phone OTP, and overage rules vary and can change. Do not promise unlimited or permanently free storage. TeraBox's own automatic phone backup is separate from a verified integration with this app.

## Current user safety notice

Until signup and two-account isolation are successfully tested, do not upload personal photos or videos to this project's cloud gallery. The existing Android APK is only a starter build.


## Latest implementation note (17 December 2026)

- Website gallery loading now uses a request-generation guard. If the signed-in account changes while an older gallery query or signed-URL request is still running, the stale result is discarded instead of being rendered into the newly signed-in account's screen. This is a client-side privacy hardening measure; it does not replace RLS and Storage ownership policies.
- Supabase security checks were run again after this change and returned no current security findings.
- Android SDK research found that Supabase's Kotlin SDK v4 is currently a public alpha (4.0.0-alpha-1) with a Maven/package namespace change to io.supabase. The last stable line shown by its release page is 3.9.0. The app will not blindly adopt an alpha dependency; Android auth implementation will use a pinned, verified dependency set and be built/tested before it is described as working.
- The official Kotlin reference documents email/password login, auth session-state observation, private Storage downloads, upload progress, and resumable upload pause/resume. These APIs will be integrated in stages, with account isolation retained as the priority.
