# Task 1 — Pay Finder (Salary Estimator)

An Android app that estimates monthly salary based on **years of experience**, **role**, and **location**.

## What It Does

- Takes 3 inputs: Experience (years), Role (dropdown), Location (dropdown)
- Looks up a base salary from a hardcoded table
- Applies a **+5% multiplier per year** of experience
- Shows the estimated pay on screen

## Tech Stack

- **Language:** Java
- **Min SDK:** 24 (Android 7.0)
- **UI:** LinearLayout, ScrollView, Material Components
- **Theme:** Dark mode (dark blue/red palette)

## What We Learned

- Android project structure (Manifest, Java, res/)
- Activity and `onCreate()` lifecycle
- XML layouts: LinearLayout, ScrollView
- `findViewById()` to connect Java to XML
- Material `TextInputLayout`, `TextInputEditText`, `AutoCompleteTextView`
- Dropdowns with `ArrayAdapter`
- Button click listeners with lambdas
- Input validation and error display
- `HashMap` for the salary lookup table
- Displaying results with `setText()`

## Files

| File | Purpose |
|---|---|
| `MainActivity.java` | App logic |
| `res/layout/activity_main.xml` | Screen design |
| `res/values/colors.xml` | Color palette |
| `res/values/strings.xml` | App name |
| `AndroidManifest.xml` | App declaration |
