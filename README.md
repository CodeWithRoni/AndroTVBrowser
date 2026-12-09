# AndroTV Browser

A small Android TV browser built with Java and the system WebView. Requires Android 8.0 or later and a working system WebView provider.

Enter an HTTPS address or search query with the TV remote. Select Page to focus the webpage. The remote Back button goes through page history before returning focus to the address bar.

## Build

Use JDK 17, Gradle 8.11.1 and Android SDK Platform 35. Run `gradle :app:lintDebug :app:assembleDebug`. The APK is at `app/build/outputs/apk/debug/app-debug.apk`.

On GitHub, open **Actions → Build Android TV APK → Run workflow**. Every push to `main` runs **Validate Android TV commit** (compile and lint). The manual APK workflow checks out the exact SHA from the newest successful validation run for `main` and records it in the run summary. Pending or failed commits are skipped. The build stops if no validation has passed yet. When the run succeeds, download **AndroTV-Browser-debug** from its artifacts and extract the ZIP to get the debug APK for sideloading.
