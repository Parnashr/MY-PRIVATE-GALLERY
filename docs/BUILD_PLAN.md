# MY PRIVATE GALLERY — Build Plan

## Goal
Build an Android app and responsive website that share the same secure backend. Each of the two family members must use a separate account and must not see the other person's media.

## Agreed design and behavior
- White and Royal Blue premium theme, subtle gold accents
- Private access only; separate account and separate library for each person
- Email/password login first; SMS OTP is deferred because SMS delivery may cost money
- Same person's account works on Android and website
- Albums, folders, favorites, search and storage usage
- Photo editing, makeup tools and video editing; preserve originals and save edits as separate copies
- Automatic backup/sync with Wi-Fi and mobile-data controls
- Upload progress, pause, resume, retry and data saver
- Never delete local phone originals automatically
- No paid service activation without explicit approval

## Current implementation status
- Website preview is published through GitHub Pages.
- `index.html` contains Supabase email/password authentication UI, private image/video upload, gallery listing and short-lived signed media URLs.
- Supabase project is active: `my-private-photo-vault` (region: ap-northeast-1).
- Private Storage bucket: `my-private-gallery`.
- Storage policies for this bucket require an authenticated user and a first path folder matching that user's Auth UID.
- `public.gallery_media` has RLS policies for authenticated users to create, read, update and delete only their own metadata rows.
- Supabase security checks currently report no findings at the queried severity.
- Brand logo: `assets/logo.svg`.
- Android app source code and APK are not yet implemented.
- Real sign-up/sign-in and upload have not yet been end-to-end tested with two separate family accounts.
- Supabase's built-in email sender only delivers to authorized project-team addresses. Custom SMTP is not configured, so ordinary external email confirmation is not ready.

## Important limits and privacy
- Do not upload real private media until both separate accounts can sign in and cross-account isolation has been tested.
- Never expose the Supabase service-role/secret key in website or Android client code. Use only a publishable key in public clients.
- Do not store private media in browser local storage as a substitute for backup.
- Do not promise a free 250 GB cloud quota. The current Supabase Free project is not sufficient for that amount; limits and plan terms can change.
- TeraBox is currently a separate backup app. Do not claim it syncs directly with this gallery unless a supported official integration is verified.
- Keep local originals safe if cloud upload fails or storage is full.

## Engineering stages
1. Finish auth email delivery configuration without disabling email confirmation.
2. Verify two separate accounts, storage access isolation and upload/download behavior using test files only.
3. Improve website error handling, file-size messaging, deletion/recovery and upload queue behavior.
4. Build the Android app and connect it to the same Supabase project.
5. Add editing, makeup, video editing, automatic sync controls and backup status.
6. Test security, reliability and app release builds before real private media is used.
