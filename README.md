# ViewSSS - Android UI Components Demonstration

This Android project demonstrates various fundamental UI components used in Android development. It's designed to showcase the basic building blocks of Android user interfaces.

## Features

The app demonstrates the following UI components:

- **TextView**: Displays static text "This is our App"
- **EditText**: Text input field with sample text "studytoright.com"
- **CheckBox**: Two checkboxes (Option1 and Option2) with interactive functionality
- **RadioButton**: Two radio buttons (Option1 and Option2) with selection logic
- **ImageButton**: Circular green button with click functionality
- **ImageView**: Large image display area with placeholder content
- **Button**: "ENTER" button that summarizes all selections

## Interactive Features

- CheckBoxes show toast messages when checked/unchecked
- RadioButtons display selection confirmations
- EditText shows entered text when focus is lost
- ImageButton responds to clicks
- ENTER button provides a summary of all selections

## How to Build and Run

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK (API level 24 or higher)
- Gradle 8.0+

### Steps to Open in Android Studio

1. **Open Android Studio**
2. **Open Project**: File → Open → Navigate to the ViewSSS folder
3. **Wait for Gradle Sync**: Android Studio will automatically sync the project
4. **Build Project**: Build → Make Project (or Ctrl+F9)
5. **Run on Device/Emulator**: Run → Run 'app' (or Shift+F10)

### Alternative: Command Line Build

```bash
# Clean the project
./gradlew clean

# Build the project
./gradlew build

# Install on connected device
./gradlew installDebug
```

## Project Structure

```
app/src/main/
├── java/com/example/viewsss/
│   └── MainActivity.kt          # Main activity with UI logic
├── res/
│   ├── layout/
│   │   └── activity_main.xml    # Main UI layout
│   └── drawable/
│       ├── edittext_background.xml
│       ├── imagebutton_background.xml
│       ├── imageview_background.xml
│       └── button_background.xml
```

## Customizations

The project includes custom drawable resources for:
- Rounded EditText with border
- Circular ImageButton with green background
- Rounded ImageView with light background
- Rounded Button with blue background

## Target Audience

This project is ideal for:
- Android development beginners
- Students learning Android UI components
- Developers wanting to understand basic Android layouts
- Anyone needing a reference for common UI patterns

## Troubleshooting

If you encounter build issues:
1. Ensure Android Studio is up to date
2. Check that all dependencies are properly synced
3. Verify that the Android SDK is properly configured
4. Try cleaning and rebuilding the project

## License

This project is created for educational purposes and demonstration.
"# viewsgroupdemo" 
