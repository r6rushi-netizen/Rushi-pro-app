# RUSHI PRO - Quick Start Guide

## 📱 Installation (5 Minutes)

### 1. Get Android Studio
- Download: https://developer.android.com/studio
- Install on your computer

### 2. Extract Project
```bash
unzip rushi-pro-native.zip
cd rushi-pro-native
```

### 3. Open in Android Studio
- File → Open → Select `rushi-pro-native` folder
- Wait for Gradle sync (1-2 minutes)

### 4. Build & Install
- Connect your Android phone via USB
- Enable USB Debugging: Settings → Developer Options → USB Debugging
- Click **Run → Run 'app'** in Android Studio
- Select your device and click OK
- App installs automatically!

---

## 🎯 Using RUSHI PRO

### Dashboard Tab
- View total candidates count
- See breakdown by category (account, ppc, mr, EYC, etc.)
- Check today's follow-ups
- Review recent activity

### Candidates Tab
- Scroll through your candidate list
- Tap any candidate to view/edit profile
- Quick actions: Call, WhatsApp, SMS, Email
- Long-press to bulk select and update status

### Search Tab
- Search by Name, Phone, Skills, Education, Address
- Filter by Category, Status, Experience, Last Contact Date
- Save filter combinations for quick access
- See total results count

### Settings Tab
- **Import Data**: Upload Excel or CSV files
- **Export Data**: Save candidates to Excel or CSV
- **Dark Mode**: Toggle light/dark theme
- **App Info**: Version and SDK details

---

## 📊 Importing Your Data

### Step 1: Prepare Excel File
Your file should have these columns:
- `name` (required)
- `phone_number` (required, unique)
- `email`
- `education`
- `address`
- `skills` (comma-separated)
- `category` (e.g., account, ppc, mr, EYC)
- `experience`
- `current_company`
- `last_contact_date`
- `notes`
- `status` (New, Contacted, Interviewed, Offered, Placed, Rejected)

### Step 2: Import in App
1. Open RUSHI PRO
2. Go to **Settings** tab
3. Tap **Import Data**
4. Select your Excel/CSV file
5. Review summary (Added, Updated, Skipped)
6. Tap **Confirm**

### Step 3: Verify
- Go to **Dashboard** to see total count
- Go to **Candidates** to browse list
- Search to verify data imported correctly

---

## 👤 Managing Candidates

### View/Edit Profile
1. Tap any candidate in the list
2. View all details
3. Tap **Edit** to modify any field
4. Tap **Save** to confirm changes

### Change Status
1. Open candidate profile
2. Tap status button (e.g., "New")
3. Select new status: New → Contacted → Interviewed → Offered → Placed → Rejected
4. Status change is logged automatically

### Add Notes
1. Open candidate profile
2. Tap **Add Note**
3. Type your note
4. Tap **Save**
5. Note appears in interaction history with timestamp

### Quick Actions
- **Call**: Tap phone icon to call candidate
- **WhatsApp**: Tap message icon to send WhatsApp
- **SMS**: Tap SMS icon to send text
- **Email**: Tap email icon to send email

---

## 📅 Interview Scheduling

### Schedule Interview
1. Open candidate profile
2. Tap **Schedule Interview**
3. Select date and time from calendar
4. Add interview notes (optional)
5. Tap **Generate Message** to create WhatsApp/SMS text
6. Tap **Send** to send message
7. Set reminders (1 day before, 1 hour before)
8. Tap **Schedule**

### Auto-Generated Message
```
Hi [Name], your interview is scheduled on [Date] at [Time]. Please confirm.
```

### View Interview History
- Open candidate profile
- Scroll to **Interviews** section
- All scheduled interviews listed with dates

---

## 🔔 Follow-up Reminders

### How It Works
- App checks daily for candidates needing follow-up
- Finds candidates with status "Contacted" and last contact > 7 days ago
- Sends notification reminder
- Works even when app is closed (offline)

### Enable Notifications
1. Go to **Settings** → **Notifications**
2. Allow RUSHI PRO notifications
3. Reminders will appear on your lock screen

---

## 📤 Exporting Data

### Export to Excel
1. Go to **Settings** tab
2. Tap **Export Data**
3. Tap **Excel**
4. File saves to Downloads folder
5. Share or backup as needed

### Export to CSV
1. Go to **Settings** tab
2. Tap **Export Data**
3. Tap **CSV**
4. File saves to Downloads folder

**Exported file includes**: All candidate fields, interaction history, interview dates

---

## 🌙 Dark Mode

### Enable Dark Mode
1. Go to **Settings** tab
2. Find **Dark Mode** toggle
3. Tap to enable/disable
4. Theme changes immediately

---

## ❓ Troubleshooting

### App Won't Install
- Ensure device runs Android 8.0 or later
- Enable "Unknown Sources" in Settings → Security
- Try uninstalling old version first

### Import Fails
- Check Excel file has `name` and `phone_number` columns
- Ensure column headers are spelled correctly
- Try CSV format instead

### Notifications Not Showing
- Settings → Apps → RUSHI PRO → Notifications → Allow
- Check device notification settings

### App Crashes
- Settings → Apps → RUSHI PRO → Storage → Clear Data
- Reinstall the app

### Slow Performance with 15,000+ Records
- This is normal for first load
- Pagination loads 50 records at a time
- Scrolling becomes smooth after initial load

---

## 🔐 Data Privacy

✅ **All data stays on your phone**
- No cloud sync
- No internet required
- No data sent to servers
- 100% offline operation

---

## 📋 Feature Checklist

- ✅ Database with 3 tables (Candidates, Interactions, Interviews)
- ✅ Excel/CSV import with duplicate detection
- ✅ Dashboard with metrics and activity
- ✅ Search by Name, Phone, Skills, Education, Address
- ✅ Filter by Category, Status, Experience, Last Contact Date
- ✅ Candidate list with pagination (50/page)
- ✅ Candidate profile with full edit capability
- ✅ Status pipeline (New → Contacted → Interviewed → Offered → Placed → Rejected)
- ✅ Interaction history with timestamps
- ✅ Interview scheduler with date/time picker
- ✅ Auto-generated WhatsApp/SMS messages
- ✅ Interview reminders (1 day before, 1 hour before)
- ✅ Daily follow-up reminders (offline)
- ✅ Dark mode toggle
- ✅ Export to Excel or CSV
- ✅ 100% offline operation
- ✅ Samsung Galaxy compatible

---

## 🎓 Tips & Tricks

1. **Bulk Update**: Long-press multiple candidates to change status in bulk
2. **Save Filters**: Create custom filter combinations and save them for quick access
3. **Search Operators**: Search works with partial matches (e.g., "john" finds "John Smith")
4. **Export Before Import**: Always export your current data before importing new data
5. **Backup Regularly**: Export data weekly to Downloads folder as backup
6. **Use Categories**: Organize candidates by category (account, ppc, mr, EYC, etc.)
7. **Add Notes**: Use notes to track candidate feedback and interactions
8. **Schedule Interviews**: Set reminders so you never miss an interview

---

## 📞 Support

For issues or questions:
1. Check this guide first
2. Review README.md for detailed documentation
3. Check INSTALLATION_GUIDE.md for build issues
4. Contact your administrator

---

**Version**: 1.0.0  
**Last Updated**: April 29, 2026  
**Status**: Ready to Use
