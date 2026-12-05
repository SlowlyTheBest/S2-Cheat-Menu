# S2 Cheat Menu (prank UI)

A small Android demo app. The feature switches only change their visual state and do not interact with Standoff 2 or any other app.

## Build APK in the cloud with GitHub Actions

1. Create a new **public or private** repository on GitHub.
2. Upload the contents of this folder to the repository root (not the ZIP file itself).
3. Open the repository's **Actions** tab.
4. Select **Build S2 Cheat Menu APK** and press **Run workflow**. A push to `main` also starts a build.
5. When the run finishes, open it and download the artifact named **S2-Cheat-Menu-debug**.
6. Extract the artifact ZIP. The installable file is `app-debug.apk`.

No Android Studio installation is needed on your PC. GitHub account sign-in is required. Never share your password or access token.

## Local build

Requires JDK 17 and Gradle 8.9: `gradle assembleDebug`.
