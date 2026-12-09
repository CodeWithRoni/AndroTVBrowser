# AndroTV Browser

A small Android TV browser built with Java and the system WebView. Requires Android 8.0 or later and a working system WebView provider.

Enter an HTTPS address or search query with the TV remote. Select Page to focus the webpage. The remote Back button goes through page history before returning focus to the address bar.

## Build

Use JDK 17, Gradle 8.11.1 and Android SDK Platform 35. Run `gradle :app:lintDebug :app:assembleDebug`. The APK is at `app/build/outputs/apk/debug/app-debug.apk`.

On GitHub, open **Actions → Build Android TV APK → Run workflow**. The workflow checks out the latest commit on `main` when the job starts and records the source commit in the run summary. When the run succeeds, download **AndroTV-Browser-debug** from its artifacts and extract the ZIP to get the debug APK for sideloading.
