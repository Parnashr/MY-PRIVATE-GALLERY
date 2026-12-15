# MY PRIVATE GALLERY — Build Plan

## Target
Build an Android app and responsive website that share one user account and one private media library.

## User requirements
- White and royal-blue premium design
- Personal/private access
- Google sign-in and mobile OTP (OTP delivery may have provider charges)
- Albums, folders, favorites, search and storage usage
- Photo editing, makeup tools and video editing
- Automatic backup/sync with Wi-Fi and mobile-data controls
- Upload progress, pause, resume, retry and data saver
- Keep originals on the phone; never delete them automatically
- Save edited media as separate copies

## Important implementation rules
- Do not store private media in browser local storage as a substitute for cloud backup.
- Do not expose media publicly. Require authenticated access and secure storage rules.
- Do not promise a free 250 GB cloud quota. Free storage limits and terms depend on the provider and can change.
- TeraBox backup is separate unless a supported official integration is verified.
- The current index.html is only a starter page, not a functioning gallery or login system.

## Next engineering stages
1. Choose and configure the shared authentication and private storage backend.
2. Build the website gallery and upload flow.
3. Build the Android app and connect it to the same backend.
4. Add editing features, backup controls and security testing.
5. Deploy the website and create signed Android release builds.