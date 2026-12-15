# MY PRIVATE GALLERY — Separate Family Accounts & TeraBox Plan

## Product requirement
One MY PRIVATE GALLERY Android app and one responsive website must support two independent people using separate accounts.

## Account isolation
- Each person signs in with their own Gallery account.
- Each person connects only their own TeraBox account through an explicitly authorized, supported integration.
- Store each user's provider connection securely on the server; never ask users to share TeraBox passwords or OTPs with the app team.
- Every media record and storage operation must be scoped to the authenticated Gallery user.
- Enforce ownership with database Row Level Security and private Storage policies. Never rely only on hiding another user's files in the interface.
- Separate albums, favorites, search, recently deleted, uploads, downloads, and backup status per user.
- No cross-account browsing or sharing by default. Sharing must be an explicit future opt-in feature.
- Provide logout and safe account switching on shared phones.

## TeraBox integration gate
- Do not claim TeraBox integration works until official API/developer access and permitted OAuth or equivalent authorization are verified.
- Do not collect or store TeraBox passwords or OTPs.
- If a supported API is unavailable, explain that TeraBox remains a separate backup app/service and do not promise automatic two-way sync.
- Keep each user's TeraBox connection independent.

## Privacy and safety
- Private-by-default accounts and media.
- Never place service-role keys, provider secrets, or private credentials in the public website or Android client, or in this public repository.
- Preserve phone originals; no automatic deletion after upload.
- Clearly show sync state and errors; pause/retry without deleting originals.

## Current implementation status
This document records requirements only. The public website is still a preview; authentication, secure backend, TeraBox integration, private media storage, and Android app are not yet implemented or verified.
