# MY PRIVATE GALLERY — Private Backend Foundation

## Status
The GitHub Pages site is a public preview only. This document defines the secure backend foundation; it does not mean authentication, cloud storage, or sync is already active.

## Security rules
- Never store photos, videos, passwords, OTPs, API secret keys, or private tokens in this public GitHub repository.
- Never upload private media to GitHub Pages.
- Use a separate backend project for MY PRIVATE GALLERY; do not reuse the Segyama Studies database.
- Every media object must be private by default and owned by one authenticated user.
- Use short-lived signed download links only after server-side ownership checks.
- Enforce per-user authorization in the database and storage policies (not just in the website UI).
- Keep original phone files unchanged. Uploading, editing, or deleting cloud copies must never silently delete local originals.
- Provide upload progress, pause/resume, retry, and clear failure messages. Never report a backup as complete until the server confirms it.
- Do not expose service-role/admin keys in browser or Android code. Use public client keys only where the provider explicitly supports them; keep privileged keys on a trusted server.
- Do not collect or share OTPs. OTP delivery may incur provider charges.

## Required backend capabilities
1. Authentication: email or Google sign-in and phone OTP, with safe account linking and recovery.
2. Private object storage: photos and videos in non-public buckets/containers.
3. Database records: owner ID, object path, original filename, media type, size, timestamps, album, and backup state.
4. Authorization: users can list/read/write only their own records and objects.
5. Sync: optional Wi-Fi/mobile-data policy, queue, resumable uploads, retries, duplicate checks, and explicit storage quota display.
6. Privacy controls: sign out, delete cloud copy, export/download, account deletion, and clear retention rules.
7. Android client and responsive website use the same backend account and media library.

## Storage and cost reality
A free backend plan cannot be assumed to provide 250 GB of private cloud storage. Free quotas, bandwidth, phone OTP, and overage rules vary by provider and can change. Do not promise unlimited or permanently free storage. TeraBox backup is separate unless a supported, authorized integration is verified; do not scrape or automate its private app.

## Implementation gate
Before connecting a provider, confirm the provider and its current free limits, create a dedicated project, configure private storage and authorization policies, and store secrets only in the provider's secret manager / GitHub Actions secrets when genuinely required. Test with dummy files first.

## Current preview warning
The current `index.html` only previews files selected in the current browser tab. It does not upload, back up, sync, or provide private login.
