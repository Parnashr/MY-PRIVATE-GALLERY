# MY PRIVATE GALLERY

A private photo and video gallery project for Android and the web.

## Design
- App name: MY PRIVATE GALLERY
- Theme: White and Royal Blue, with subtle gold accents
- Access: private accounts; each family member uses a separate account and sees only their own files

## Current project status
- Website preview is published with email/password sign-up and sign-in UI.
- The website includes a private upload and gallery display flow connected to Supabase.
- The Supabase private Storage bucket is `my-private-gallery`; authenticated storage policies restrict each account to its own user-ID folder.
- The gallery metadata table has per-user row-level security policies.
- A logo is available at `assets/logo.svg`.
- Android application source and installable APK are not built yet.
- Email confirmation for ordinary external email addresses is not ready: custom SMTP has not been configured. Do not upload private media until sign-in and account isolation have been tested.

## Planned features
- One account and media library per person, shared between that person's Android app and website
- Albums, folders, favorites, search and storage usage
- Photo editing, makeup tools and video editing
- Automatic backup/sync with Wi-Fi and mobile-data controls
- Upload progress, pause, resume, retry and data saver
- Keep phone originals; never delete them automatically
- Save edited media as separate copies

## Privacy and cost notes
- Never put private photos, videos, passwords, service-role keys or other secrets in this public GitHub repository.
- Media storage is private and must remain authenticated.
- Supabase Free storage is limited and is not a 250 GB or 1 TB replacement. Provider limits and free-plan terms can change.
- TeraBox backup is separate; direct integration has not been verified.
- No paid plan or subscription should be activated without the owner's explicit approval.

## Website
https://parnashr.github.io/MY-PRIVATE-GALLERY/
