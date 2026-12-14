# GhostBoard

GhostBoard is a minimal Android custom input method with an invisible QWERTY touch surface. It is intended for situations such as screen recording where the keyboard should not be visually shown.

## Important limitations

- This is a starter project, not a precompiled APK.
- Android/ColorOS may still display system navigation UI, an IME switcher, or other system elements.
- The invisible keyboard still occupies the normal on-screen keyboard area and intercepts touches there.
- Touch zones are evenly divided across each row; they are **not an exact pixel-for-pixel Gboard clone**. Screen size, keyboard height, Minecraft's text field, and Android navigation mode can affect alignment.
- This project does not use Shizuku or root. A custom IME is the appropriate Android mechanism.
- Use only in apps and situations where you can safely type without seeing the keys. Test in a harmless text field first.

## Build

1. Install Android Studio on a computer and open this `GhostBoard` folder.
2. Let Gradle sync and install any requested Android SDK platform/build tools.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Android Studio will create the debug APK under `app/build/outputs/apk/debug/`.

## Install and enable

1. Install the APK on your Android device.
2. Open GhostBoard.
3. Tap **Open keyboard settings**, enable GhostBoard, and accept Android's system warning.
4. Return and tap **Choose current keyboard**, then select GhostBoard.
5. Test it in a normal text field before using it in Minecraft.

To return to Gboard, use Android's keyboard picker and select Gboard.

## Current layout

Four rows: QWERTY / home row / Shift + letters + Delete / symbols + comma + space + period + Enter.

The view intentionally draws no keys or labels. Touching a zone sends its corresponding character or editing action.


## Build using only an Android phone (GitHub Actions)

This project includes `.github/workflows/build.yml` for a cloud build.

1. Sign in to GitHub in your phone browser and create a new repository.
2. Extract this ZIP on your phone, then upload the **contents** of the `GhostBoard` folder to the repository (keep the `.github/workflows/build.yml` path; enable showing hidden files if your file manager hides `.github`).
3. In the repository, open **Actions** and allow workflows if GitHub asks.
4. Open **Build GhostBoard APK** and tap **Run workflow** (or wait for the first push build).
5. When the run finishes, open it and download the `GhostBoard-debug-apk` artifact.
6. Extract the downloaded artifact ZIP; it contains `app-debug.apk`. Install that APK on your phone.

GitHub Actions builds the app on GitHub's computers, so you do not need Android Studio or a personal computer. GitHub may require account verification or workflow permissions.
