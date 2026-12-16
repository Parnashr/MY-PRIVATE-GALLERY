# Android app — MY PRIVATE GALLERY

## Current status
A first native Android (Jetpack Compose) project has been added.

Included now:
- White and Royal Blue branded home screen
- Photos, Videos, Favorites and Backup entry cards (visual starter UI)
- Clear privacy note that phone originals are not automatically deleted
- GitHub Actions workflow to build a debug APK and publish it as an Actions artifact

Not connected yet:
- Supabase email/password authentication
- Private gallery upload/download
- Automatic phone media scanning or sync
- Photo/makeup/video editing
- Vault PIN/biometric lock

These features must be added and tested before this is treated as a working private gallery. Do not store real private media in the starter app yet.

## Build
GitHub Actions runs **Android Build** on changes to Android source or manually from the Actions tab. A successful run will provide the debug APK artifact.

## App identity
- Name: MY PRIVATE GALLERY
- Package: com.myprivategallery
- Theme: White and Royal Blue
- Minimum Android version: Android 8.0 (API 26)
- Current version: 0.1.0 (starter)
