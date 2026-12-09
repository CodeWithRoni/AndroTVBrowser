# AndroTV Browser

A small Android TV browser built with Java and the system WebView. Requires Android 8.0 or later and a working system WebView provider.

Enter an HTTPS address or search query with the TV remote. Select Page to focus the webpage. The remote Back button goes through page history before returning focus to the address bar.

## Build

Use JDK 17, Gradle 8.11.1 and Android SDK Platform 35. Run `gradle :app:lintDebug :app:assembleDebug`. The APK is at `app/build/outputs/apk/debug/app-debug.apk`.

On GitHub, open **Actions → Build Android TV APK**, select a run and download the **AndroTV-Browser-debug** artifact. Extract the ZIP to get the debug APK for sideloading.
