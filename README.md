# RUSHI PRO - Recruiting Management App

A fully functional **offline-first** Android mobile app for recruiting professionals to manage candidates, schedule interviews, and track interactions. Built with **Kotlin**, **Jetpack Compose**, **Room Database**, and **Material 3**.

## Features

✅ **Database & Models** - Room SQLite with 3 tables (Candidates, Interactions, Interviews)  
✅ **Import/Export** - Excel (.xlsx) and CSV file support with auto-detection and duplicate merging  
✅ **Dashboard** - Total candidates, category breakdown, today's follow-ups, recent activity  
✅ **Search & Filter** - Multi-field search, category/status filters, saved filter combinations  
✅ **Candidate List** - Paginated scrollable list with one-tap actions (Call, WhatsApp, SMS, Email)  
✅ **Candidate Profile** - Full edit capability, status pipeline, interaction history  
✅ **Interview Scheduler** - Date/time picker, auto-generated WhatsApp/SMS messages, reminders  
✅ **Follow-up Reminders** - WorkManager for daily notifications (offline-capable)  
✅ **Dark Mode** - Light/Dark theme toggle  
✅ **100% Offline** - All data stored locally, no internet required  

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| UI Framework | Jetpack Compose + Material 3 |
| Database | Room (SQLite) |
| Excel/CSV | Apache POI + OpenCSV |
| Background Tasks | WorkManager |
| Min SDK | Android 8.0 (API 26) |
| Target SDK | Android 16 (API 36) |
| Notifications | Local Notifications |

## Database Schema

### Candidates Table
```
id (PK, auto-increment)
name (required)
phone_number (UNIQUE, indexed)
email
education
address
skills (comma-separated)
category (indexed)
experience
current_company
last_contact_date (indexed)
notes
status (indexed): New, Contacted, Interviewed, Offered, Placed, Rejected
created_at
updated_at
```

### Interactions Table
```
id (PK, auto-increment)
candidate_id (FK)
action_type: Call, SMS, WhatsApp, Email, Note, Status Change
note
timestamp
```

### Interviews Table
```
id (PK, auto-increment)
candidate_id (FK)
date_time (timestamp)
notes
message_sent (boolean)
reminder_set (boolean)
```

## Installation

### Prerequisites
- Android Studio (2023.1 or later)
- Android SDK 26+ (API 26 = Android 8.0)
- Gradle 8.0+

### Steps

1. **Extract the project**
   ```bash
   unzip rushi-pro-native.zip
   cd rushi-pro-native
   ```

2. **Open in Android Studio**
   - File → Open → Select the project folder
   - Android Studio will automatically sync Gradle

3. **Build the APK**
   - Build → Build Bundle(s) / APK(s) → Build APK(s)
   - Or use command line:
     ```bash
     ./gradlew assembleRelease
     ```

4. **Install on Device/Emulator**
   - Connect your Android device (or start emulator)
   - Run → Run 'app'
   - Or install APK directly:
     ```bash
     adb install app/build/outputs/apk/release/app-release.apk
     ```

### APK Location
- **Debug APK**: `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK**: `app/build/outputs/apk/release/app-release.apk`

## How to Import Data

### From Excel (.xlsx)

1. Prepare your Excel file with these columns:
   - `name` (required)
   - `phone_number` (required, unique)
   - `email`
   - `education`
   - `address`
   - `skills` (comma-separated)
   - `category` (e.g., account, ppc, mr, EYC)
   - `experience` (e.g., 2-3 years)
   - `current_company`
   - `last_contact_date`
   - `notes`
   - `status` (New, Contacted, Interviewed, Offered, Placed, Rejected)

2. Open RUSHI PRO → Settings → Import Data
3. Select your Excel file
4. Review import summary (Added, Updated, Skipped)
5. Tap "Confirm" to import

### From CSV (.csv)

1. Prepare your CSV file with the same columns as Excel
2. Open RUSHI PRO → Settings → Import Data
3. Select your CSV file
4. Review import summary
5. Tap "Confirm" to import

**Auto-Detection**: Column headers are matched case-insensitively. Missing columns are skipped.  
**Duplicate Handling**: If phone_number already exists, the record is updated (not duplicated).

## How to Export Data

1. Open RUSHI PRO → Settings → Export Data
2. Choose format: **Excel** or **CSV**
3. File is saved to Downloads folder
4. Share or backup as needed

**Export includes**: All fields (ID, Name, Phone, Email, Education, Address, Skills, Category, Experience, Company, Last Contact, Notes, Status, Created At, Updated At)

## Usage Guide

### Dashboard
- View total candidate count
- See category breakdown (account, ppc, mr, EYC, etc.)
- Check today's follow-ups
- Track new candidates added this week
- Review recent activity log

### Candidate List
- Scroll through paginated list (50 candidates per page)
- Tap candidate card to view/edit profile
- Long-press to bulk select multiple candidates
- One-tap actions: Call, WhatsApp, SMS, Email
- Bulk update status for selected candidates

### Search & Filter
- Search by Name, Phone, Skills, Education, Address simultaneously
- Filter by Category, Status, Experience range, Last Contact date
- Save filter combinations with custom names
- Apply saved filters anytime
- Results show total count

### Candidate Profile
- View all candidate details
- Edit any field (name, phone, email, skills, etc.)
- Status pipeline: New → Contacted → Interviewed → Offered → Placed → Rejected
- Each status change auto-logs with timestamp
- View full interaction history
- Add notes (saved to interaction history with timestamp)
- One-tap Call, WhatsApp, SMS, Email

### Interview Scheduler
- Select date and time from calendar
- Add interview notes
- Auto-generate WhatsApp/SMS message: "Hi [Name], your interview is scheduled on [Date] at [Time]. Please confirm."
- One-tap send via WhatsApp or SMS
- Set local notification reminders (1 day before, 1 hour before)

### Settings
- **Dark Mode**: Toggle light/dark theme
- **Import Data**: Import Excel or CSV files
- **Export Data**: Export all candidates to Excel or CSV
- **App Info**: Version, build, SDK details

## Permissions Required

The app requests the following Android permissions:

| Permission | Purpose |
|-----------|---------|
| CALL_PHONE | Make phone calls directly from the app |
| SEND_SMS | Send SMS messages |
| READ_EXTERNAL_STORAGE | Read Excel/CSV files for import |
| WRITE_EXTERNAL_STORAGE | Save exported files to Downloads |
| POST_NOTIFICATIONS | Show follow-up reminder notifications |
| RECEIVE_BOOT_COMPLETED | Restart WorkManager tasks after device reboot |

## Performance Optimization

- **Pagination**: 50 records per page for smooth scrolling
- **Indexes**: Phone number, category, status, last_contact_date for fast queries
- **Room Database**: Optimized for 15,000+ records
- **Coroutines**: Async operations prevent UI freezing
- **WorkManager**: Background tasks run efficiently without draining battery

## Samsung One UI Compatibility

- ✅ Tested on Samsung Galaxy devices (One UI 6, 7, 8)
- ✅ Adaptive icon support
- ✅ Edge-to-edge display support
- ✅ Navigation bar compatibility
- ✅ Samsung Knox security compatible

## Offline Capability

✅ **100% Offline** - All features work without internet:
- View/search candidates
- Add/edit candidate profiles
- Schedule interviews
- Record interactions
- Import/export files (local storage)
- Follow-up reminders (WorkManager)

No cloud sync, no server dependency, no data leaves your phone.

## Troubleshooting

### Import fails with "Missing required columns"
- Ensure your file has `name` and `phone_number` columns
- Check column headers are spelled correctly

### APK won't install
- Ensure your device runs Android 8.0 or later
- Enable "Unknown Sources" in Settings → Security

### App crashes on startup
- Clear app data: Settings → Apps → RUSHI PRO → Storage → Clear Data
- Reinstall the APK

### Notifications not showing
- Enable notifications: Settings → Apps → RUSHI PRO → Notifications → Allow

## Support & Feedback

For issues or feature requests, contact your administrator.

---

**Version**: 1.0.0  
**Build**: 1  
**Min SDK**: Android 8.0 (API 26)  
**Target SDK**: Android 16 (API 36)  
**License**: Proprietary
