# Android Calculator App - Step-by-Step Guide

## Phase 1: Prepare the Code (What You Just Got)

I've created a basic calculator app prototype with:
- ✅ MainActivity.java - Main logic for calculator
- ✅ activity_main.xml - Beautiful UI layout with GridLayout
- ✅ AndroidManifest.xml - App configuration
- ✅ build.gradle - Build configuration
- ✅ README.md - Documentation
- ✅ .gitignore - Git ignore file

---

## Phase 2: Initialize Git & Push to GitHub

### Step 1: Initialize Git locally
```bash
cd /Users/apple/Calculator
git init
git add .
git commit -m "Initial commit: Basic Calculator app prototype"
```

### Step 2: Create a GitHub Repository
1. Go to https://github.com/new
2. Create a new repo named "Calculator"
3. DO NOT initialize with README (you already have one)
4. Copy the repository URL

### Step 3: Push to GitHub
```bash
git remote add origin https://github.com/YOUR_USERNAME/Calculator.git
git branch -M main
git push -u origin main
```

---

## Phase 3: Open in Android Studio

### Option A: Clone from GitHub (Recommended)
1. Open **Android Studio**
2. Click **"File"** → **"New"** → **"Project from Version Control"**
3. Paste your GitHub URL
4. Click **"Clone"**
5. Android Studio will automatically:
   - Download the project
   - Create proper folder structure
   - Set up Gradle configuration

### Option B: Manual Setup in Android Studio
If the above doesn't work perfectly:

1. **File** → **New** → **Android Project**
2. Choose: **Empty Activity**
3. Name: **Calculator**
4. Package: **com.example.calculator**
5. **Finish** (let Android Studio create the full project)
6. Copy-paste the code files from this repo into the project
7. Update paths to match Android Studio's structure

---

## Phase 4: Project Structure in Android Studio

After cloning/opening, your project should look like:
```
Calculator/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/example/calculator/
│   │       │       └── MainActivity.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml
│   │       │   └── values/
│   │       │       └── strings.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

---

## Phase 5: Run the App

### Option 1: Run on Emulator
1. **Tools** → **Device Manager**
2. Click **Create Virtual Device**
3. Choose a device (e.g., Pixel 5)
4. Select Android version (API 24+)
5. **Finish**
6. Click the green **▶ Run** button or press `Shift+F10`

### Option 2: Run on Physical Device
1. Enable USB Debugging on your Android phone
2. Connect via USB
3. Click **Run**

---

## Important Notes About the Code

### Files Created:
- **MainActivity.java** - Handles calculator logic
  - `onNumberClick()` - Appends digits to display
  - `onOperationClick()` - Stores operation
  - `onEqualsClick()` - Calculates result
  - `onClearClick()` - Resets everything

- **activity_main.xml** - UI with GridLayout
  - Display field (EditText)
  - 20 buttons in a 4x5 grid
  - Numbers, operations, equals, clear, delete

---

## What You Need to Fix in Android Studio

⚠️ **Important:** Some things won't be complete until you open in Android Studio:

1. **Button Styling** - Create drawable resources:
   - `drawable/button_bg_number.xml`
   - `drawable/button_bg_operation.xml`
   - `drawable/button_bg_equals.xml`
   - `drawable/button_bg_clear.xml`
   - `drawable/button_bg_delete.xml`
   - `drawable/display_background.xml`

2. **The DEL button** - Add this method to MainActivity:
```java
public void onDeleteClick(View view) {
    if (!input.isEmpty()) {
        input = input.substring(0, input.length() - 1);
        display.setText(input);
    }
}
```

3. **Create strings.xml** in `res/values/`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Calculator</string>
</resources>
```

---

## Recommended Workflow Summary

1. ✅ **Done:** Code files created in VS Code
2. **Next:** Push to GitHub (Steps in Phase 2)
3. **Then:** Clone in Android Studio (Phase 3)
4. **Then:** Fix styling and add missing resources
5. **Finally:** Run and test on emulator/device

---

## Troubleshooting

### "Cannot find symbol" errors?
- Right-click project → **Gradle** → **Sync Now**
- Check that MainActivity imports are correct

### Layout doesn't look right?
- Review `activity_main.xml` in Android Studio's Layout Preview
- Adjust colors and sizes as needed

### App crashes on startup?
- Check **Logcat** (bottom of Android Studio)
- Ensure all resource files exist
- Verify package name matches: `com.example.calculator`

---

## Next Steps (Optional Enhancements)

1. Add percentage operation
2. Improve decimal handling
3. Add scientific functions
4. Save calculation history
5. Add dark/light theme
6. Improve error handling

Good luck! 🚀
