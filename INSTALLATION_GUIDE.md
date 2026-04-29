# RUSHI PRO - Installation & Build Guide

## Quick Start

### Prerequisites

1. **Android Studio** (2023.1 or later)
   - Download: https://developer.android.com/studio
   - Install on Windows, Mac, or Linux

2. **Android SDK**
   - Min SDK: Android 8.0 (API 26)
   - Target SDK: Android 16 (API 36)
   - Android Studio will prompt to install during first launch

3. **Java Development Kit (JDK)**
   - JDK 17 or later
   - Android Studio includes JDK 17

4. **Gradle**
   - Gradle 8.0+ (included in project)

### System Requirements

| Component | Requirement |
|-----------|------------|
| RAM | 8GB minimum (16GB recommended) |
| Disk Space | 10GB for Android Studio + SDK |
| OS | Windows 10+, macOS 10.14+, Linux (Ubuntu 18.04+) |
| Processor | Intel/AMD x64 or Apple Silicon |

## Installation Steps

### Step 1: Extract Project

```bash
# Extract the compressed archive
unzip rushi-pro-native.zip
cd rushi-pro-native

# Or if you have tar.gz
tar -xzf rushi-pro-native.tar.gz
cd rushi-pro-native
```

### Step 2: Open in Android Studio

1. Launch **Android Studio**
2. Click **File → Open** (or **Open Project**)
3. Navigate to the `rushi-pro-native` folder
4. Click **Open**
5. Android Studio will automatically sync Gradle

**Wait for sync to complete** (1-2 minutes on first launch)

### Step 3: Configure Android SDK

If prompted:
1. Click **Tools → SDK Manager**
2. Go to **SDK Platforms** tab
3. Check:
   - Android 8.0 (API 26) - Min SDK
   - Android 16 (API 36) - Target SDK
4. Click **Apply** → **OK**
5. Accept licenses and install

### Step 4: Build the Project

#### Build Debug APK (for testing)

```bash
# Using Android Studio
Build → Build Bundle(s) / APK(s) → Build APK(s)

# Or using command line
./gradlew assembleDebug
```

**Output**: `app/build/outputs/apk/debug/app-debug.apk`

#### Build Release APK (for distribution)

```bash
# Using command line
./gradlew assembleRelease

# Or in Android Studio
Build → Build Bundle(s) / APK(s) → Build APK(s) → Release
```

**Output**: `app/build/outputs/apk/release/app-release.apk`

## Installation on Device/Emulator

### Option A: Using Android Studio (Recommended)

1. Connect your Android device via USB
2. Enable Developer Mode on device:
   - Settings → About Phone → Tap "Build Number" 7 times
   - Back → Developer Options → Enable USB Debugging
3. In Android Studio: **Run → Run 'app'**
4. Select your device and click **OK**
5. App will install and launch automatically

### Option B: Using Command Line

```bash
# List connected devices
adb devices

# Install debug APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Install release APK
adb install app/build/outputs/apk/release/app-release.apk

# Uninstall app
adb uninstall com.rushipro.recruiting
```

### Option C: Using Emulator

1. In Android Studio: **Tools → Device Manager**
2. Click **Create Device**
3. Select device model (e.g., Pixel 6)
4. Select Android 8.0 (API 26) or higher
5. Click **Finish**
6. Start the emulator
7. Run app (Run → Run 'app')

## Testing on Samsung Galaxy Device

### Recommended Devices

- Samsung Galaxy A12 (One UI 3.1)
- Samsung Galaxy A22 (One UI 3.1)
- Samsung Galaxy S21 (One UI 3.1+)
- Samsung Galaxy S22 (One UI 4.1+)
- Samsung Galaxy S23 (One UI 5.1+)

### Verification Steps

1. **Install APK** on Samsung device
2. **Grant Permissions** when prompted:
   - Phone calls
   - SMS messages
   - File access
   - Notifications
3. **Test Dashboard**: View metrics
4. **Test Import**: Import your Excel file
5. **Test Search**: Search by name/phone
6. **Test Interview Scheduler**: Schedule an interview
7. **Test Notifications**: Check follow-up reminders

## Importing Your Data

### Prepare Excel File

Ensure your Excel file has these columns:
- `name` (required)
- `phone_number` (required, unique)
- `email`
- `education`
- `address`
- `skills` (comma-separated)
- `category` (account, ppc, mr, EYC, etc.)
- `experience`
- `current_company`
- `last_contact_date`
- `notes`
- `status` (New, Contacted, Interviewed, Offered, Placed, Rejected)

### Import Steps

1. Open RUSHI PRO app
2. Go to **Settings** tab
3. Tap **Import Data**
4. Select your Excel/CSV file
5. Review import summary:
   - X added
   - Y updated
   - Z skipped
6. Tap **Confirm** to import
7. Check **Dashboard** to verify import

## Build Troubleshooting

### Issue: Gradle Sync Fails

**Solution:**
```bash
# Clean gradle cache
./gradlew clean

# Sync again
./gradlew sync
```

### Issue: "SDK location not found"

**Solution:**
1. Create `local.properties` file in project root:
   ```
   sdk.dir=/path/to/android/sdk
   ```
2. On Windows: `C:\Users\YourName\AppData\Local\Android\sdk`
3. On Mac: `/Users/YourName/Library/Android/sdk`
4. On Linux: `~/Android/Sdk`

### Issue: APK Installation Fails

**Solution:**
```bash
# Uninstall existing app
adb uninstall com.rushipro.recruiting

# Install fresh
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Issue: "Unsupported class-file format"

**Solution:**
- Ensure JDK 17 is being used
- In Android Studio: File → Project Structure → SDK Location
- Check JDK version is 17+

### Issue: Out of Memory During Build

**Solution:**
Edit `gradle.properties`:
```
org.gradle.jvmargs=-Xmx4096m
```

## Development Workflow

### Making Changes

1. Edit Kotlin files in `app/src/main/kotlin/`
2. Edit UI layouts in `app/src/main/res/`
3. Sync Gradle: **File → Sync Now**
4. Build: **Build → Build APK(s)**
5. Test: **Run → Run 'app'**

### Common Edits

- **Change colors**: `app/src/main/res/values/colors.xml`
- **Change strings**: `app/src/main/res/values/strings.xml`
- **Change theme**: `app/src/main/kotlin/.../ui/theme/Theme.kt`
- **Add features**: Create new files in appropriate packages

## Performance Optimization

### For Faster Builds

```bash
# Parallel builds
org.gradle.parallel=true

# Build caching
org.gradle.caching=true

# Disable unused features
android.enableBuildCache=true
```

### For Faster Testing

- Use emulator with hardware acceleration enabled
- Or test on physical device connected via USB

## Release Build

### Generate Signed APK

1. **Create Keystore** (one-time):
   ```bash
   keytool -genkey -v -keystore my-release-key.jks \
     -keyalg RSA -keysize 2048 -validity 10000 \
     -alias my-key-alias
   ```

2. **Build Signed Release APK**:
   ```bash
   ./gradlew assembleRelease \
     -PkeyStore=path/to/my-release-key.jks \
     -PkeyStorePassword=your_password \
     -PkeyAlias=my-key-alias \
     -PkeyPassword=your_key_password
   ```

3. **Output**: `app/build/outputs/apk/release/app-release.apk`

### Upload to Google Play Store

1. Create Google Play Developer account ($25 one-time)
2. Create new app in Play Console
3. Upload signed APK
4. Fill in app details (description, screenshots, etc.)
5. Submit for review

## Command Reference

| Command | Purpose |
|---------|---------|
| `./gradlew clean` | Clean build artifacts |
| `./gradlew assembleDebug` | Build debug APK |
| `./gradlew assembleRelease` | Build release APK |
| `./gradlew test` | Run unit tests |
| `./gradlew lint` | Check code quality |
| `adb devices` | List connected devices |
| `adb install app.apk` | Install APK on device |
| `adb uninstall package.name` | Uninstall app |
| `adb logcat` | View device logs |

## Next Steps

1. ✅ Extract project
2. ✅ Open in Android Studio
3. ✅ Sync Gradle
4. ✅ Build debug APK
5. ✅ Test on device
6. ✅ Import your Excel data
7. ✅ Test all features
8. ✅ Build release APK
9. ✅ (Optional) Upload to Play Store

## Support

- **Android Studio Help**: Help → Android Studio Help
- **Gradle Issues**: https://gradle.org/help
- **Room Database**: https://developer.android.com/training/data-storage/room
- **Jetpack Compose**: https://developer.android.com/jetpack/compose

---

**Version**: 1.0.0  
**Last Updated**: April 29, 2026
