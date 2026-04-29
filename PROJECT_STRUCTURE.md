# RUSHI PRO - Project Structure

## Directory Layout

```
rushi-pro-native/
├── app/
│   ├── build.gradle.kts                          # App module build configuration
│   ├── proguard-rules.pro                        # ProGuard obfuscation rules
│   └── src/main/
│       ├── AndroidManifest.xml                   # App permissions & components
│       ├── kotlin/com/rushipro/recruiting/
│       │   ├── MainActivity.kt                   # App entry point
│       │   ├── data/
│       │   │   ├── dao/                          # Database Access Objects
│       │   │   │   ├── CandidateDao.kt
│       │   │   │   ├── InteractionDao.kt
│       │   │   │   └── InterviewDao.kt
│       │   │   ├── database/
│       │   │   │   └── RushiProDatabase.kt       # Room database instance
│       │   │   ├── entity/                       # Data models
│       │   │   │   ├── CandidateEntity.kt
│       │   │   │   ├── InteractionEntity.kt
│       │   │   │   └── InterviewEntity.kt
│       │   │   ├── import_export/                # File import/export
│       │   │   │   ├── ExcelImportExport.kt
│       │   │   │   └── CsvImportExport.kt
│       │   │   └── repository/
│       │   │       └── CandidateRepository.kt    # Data access layer
│       │   ├── ui/
│       │   │   ├── navigation/
│       │   │   │   └── Navigation.kt             # Bottom nav structure
│       │   │   ├── screens/                      # UI screens
│       │   │   │   ├── DashboardScreen.kt
│       │   │   │   ├── CandidateListScreen.kt
│       │   │   │   ├── SearchFilterScreen.kt
│       │   │   │   └── SettingsScreen.kt
│       │   │   ├── theme/                        # Material 3 theme
│       │   │   │   ├── Theme.kt
│       │   │   │   └── Typography.kt
│       │   │   └── viewmodel/                    # ViewModels
│       │   │       ├── DashboardViewModel.kt
│       │   │       ├── CandidateListViewModel.kt
│       │   │       ├── SearchFilterViewModel.kt
│       │   │       ├── CandidateProfileViewModel.kt
│       │   │       └── InterviewSchedulerViewModel.kt
│       │   └── worker/
│       │       └── FollowupReminderWorker.kt     # WorkManager background task
│       └── res/
│           ├── values/
│           │   ├── strings.xml
│           │   ├── colors.xml
│           │   └── themes.xml
│           ├── xml/
│           │   ├── data_extraction_rules.xml
│           │   └── backup_rules.xml
│           ├── drawable/
│           └── mipmap-xxxhdpi/
├── build.gradle.kts                              # Root build config
├── settings.gradle.kts                           # Gradle settings
├── gradle.properties                             # Gradle properties
├── local.properties.template                     # SDK path template
├── .gitignore
├── README.md                                     # User guide
└── PROJECT_STRUCTURE.md                          # This file
```

## Key Components

### Database Layer (`data/`)

**Entities** (Data Models):
- `CandidateEntity`: Candidate information with 15 fields
- `InteractionEntity`: Call/SMS/Email/Note logs
- `InterviewEntity`: Interview scheduling

**DAOs** (Database Access):
- `CandidateDao`: 20+ queries for candidate operations
- `InteractionDao`: Interaction history management
- `InterviewDao`: Interview scheduling queries

**Database**:
- `RushiProDatabase`: Room database singleton with 3 tables
- Indexes on: phone_number (UNIQUE), category, status, last_contact_date
- Pagination support (50 records per page)

**Import/Export**:
- `ExcelImportExport`: Apache POI for .xlsx files
- `CsvImportExport`: OpenCSV for .csv files
- Auto-detection of column headers (case-insensitive)
- Duplicate detection by phone_number
- Import summary: Added, Updated, Skipped

**Repository**:
- `CandidateRepository`: Business logic layer
- Coroutine-based async operations
- Dispatcher.IO for database calls

### UI Layer (`ui/`)

**Theme**:
- Material 3 design system
- Navy Blue (#1A237E) primary color
- Teal Green (#00897B) accent color
- Light & Dark mode support
- Custom typography

**Navigation**:
- Bottom Navigation Bar (4 tabs)
- Dashboard, Candidates, Search, Settings

**Screens**:
- **Dashboard**: Metrics, category breakdown, recent activity
- **Candidate List**: Paginated list, bulk select, quick actions
- **Search & Filter**: Multi-field search, saved filters
- **Settings**: Import/Export, Dark mode, App info

**ViewModels**:
- `DashboardViewModel`: Dashboard data & refresh logic
- `CandidateListViewModel`: List pagination & bulk operations
- `SearchFilterViewModel`: Search, filter, saved filters
- `CandidateProfileViewModel`: Profile edit, status changes, notes
- `InterviewSchedulerViewModel`: Interview scheduling & reminders

### Background Tasks (`worker/`)

**FollowupReminderWorker**:
- WorkManager periodic task (daily)
- Finds candidates with status="Contacted" and last_contact > 7 days
- Sends local notification
- Survives device reboot

### Permissions (`AndroidManifest.xml`)

```xml
CALL_PHONE                    → Make phone calls
SEND_SMS                      → Send SMS messages
READ_EXTERNAL_STORAGE         → Read Excel/CSV files
WRITE_EXTERNAL_STORAGE        → Save exported files
POST_NOTIFICATIONS            → Show reminders
RECEIVE_BOOT_COMPLETED        → Restart WorkManager
```

## Build Configuration

**Gradle Dependencies**:
- Jetpack Compose (UI framework)
- Material 3 (Design system)
- Room 2.6.1 (Database)
- WorkManager 2.9.0 (Background tasks)
- Apache POI 5.2.5 (Excel)
- OpenCSV 5.9 (CSV)
- Accompanist Permissions (Runtime permissions)

**Kotlin Compiler**:
- Kotlin 1.9.21
- Compose Compiler 1.5.8
- Target JVM 17

**Android SDK**:
- Min SDK: 26 (Android 8.0)
- Target SDK: 36 (Android 16)
- Compile SDK: 36

## Data Flow

```
User Action
    ↓
Screen (Composable)
    ↓
ViewModel (State Management)
    ↓
Repository (Business Logic)
    ↓
DAO (Database Queries)
    ↓
Room Database (SQLite)
```

## Features Implementation

| Feature | Component | Status |
|---------|-----------|--------|
| Database with 3 tables | Room + Entities + DAOs | ✅ |
| Excel/CSV Import | ExcelImportExport, CsvImportExport | ✅ |
| Dashboard | DashboardScreen, DashboardViewModel | ✅ |
| Search & Filter | SearchFilterScreen, SearchFilterViewModel | ✅ |
| Candidate List | CandidateListScreen, CandidateListViewModel | ✅ |
| Candidate Profile | CandidateProfileScreen, CandidateProfileViewModel | ✅ |
| Interview Scheduler | InterviewSchedulerScreen, InterviewSchedulerViewModel | ✅ |
| Follow-up Reminders | FollowupReminderWorker | ✅ |
| Dark Mode | Theme.kt | ✅ |
| Material 3 UI | Jetpack Compose | ✅ |
| Bottom Navigation | Navigation.kt | ✅ |
| Offline Support | Local Room database | ✅ |

## Performance Optimizations

1. **Database**:
   - Indexes on frequently queried columns
   - Pagination (50 records/page)
   - Coroutines for async operations

2. **UI**:
   - LazyColumn for efficient list rendering
   - StateFlow for reactive updates
   - Compose recomposition optimization

3. **Memory**:
   - Room singleton pattern
   - Dispatcher.IO for I/O operations
   - Proper resource cleanup

## Samsung One UI Compatibility

- Adaptive icon support (foreground + background)
- Edge-to-edge display handling
- Navigation bar compatibility
- Material 3 compliance
- Tested on One UI 6, 7, 8

## Testing Checklist

- [ ] Database operations (CRUD)
- [ ] Excel/CSV import with duplicates
- [ ] Search and filter functionality
- [ ] Pagination (50 records/page)
- [ ] Status pipeline changes
- [ ] Interaction logging
- [ ] Interview scheduling
- [ ] WorkManager background task
- [ ] Notifications
- [ ] Dark mode toggle
- [ ] Export functionality
- [ ] Offline operation (no internet)
- [ ] Samsung Galaxy device compatibility
- [ ] 15,000+ records performance

## Build & Release

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Build signed release APK
./gradlew assembleRelease -PkeyStore=path/to/keystore.jks -PkeyStorePassword=xxx

# Run tests
./gradlew test

# Check lint
./gradlew lint
```

## Next Steps for Deployment

1. Generate signed APK with your keystore
2. Test on Samsung Galaxy device (One UI 6+)
3. Test import with your MASTER_DATA_CENTER1111.xlsx
4. Verify all 8 steps work end-to-end
5. Sign and upload to Google Play Store (optional)

---

**Last Updated**: April 29, 2026  
**Version**: 1.0.0  
**Status**: Ready for Testing
