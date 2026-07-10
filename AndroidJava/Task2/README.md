# Task 2 — Quick Calc (Basic Calculator)

A simple Android calculator built with Java that supports basic arithmetic operations and parentheses.

## What It Does

- Basic math: **add (+), subtract (-), multiply (*), divide (/)**
- Supports **parentheses** `( )`
- Supports **decimal numbers**
- **DEL** button removes last character
- **C** button clears everything
- Shows the expression on top, result on bottom

## Tech Stack

- **Language:** Java
- **Min SDK:** 24 (Android 7.0)
- **UI:** LinearLayout, GridLayout, Material Components
- **Theme:** Dark mode (dark blue/teal/green palette)

## How It Works

### UI Layout
```
LinearLayout (vertical)
├── MaterialCardView (display area)
│   ├── displayText  → shows the expression
│   └── resultText   → shows the result
└── GridLayout (5 rows x 4 columns = 20 buttons)
    ├── Row 1: C    DEL  (    )
    ├── Row 2: 7    8    9    /
    ├── Row 3: 4    5    6    *
    ├── Row 4: 1    2    3    -
    └── Row 5: 0    .    +    =
```

### Expression Evaluation

Instead of using an external script engine, this app uses a **custom recursive descent parser**:

- `parseExpression()` — handles `+` and `-`
- `parseTerm()` — handles `*` and `/`
- `parseFactor()` — handles numbers and parentheses

Grammar:
```
expression = term (('+' | '-') term)*
term       = factor (('*' | '/') factor)*
factor     = number | '(' expression ')'
```

## What We Learned

- GridLayout for button arrangements
- Shared click listeners for multiple buttons
- StringBuilder for building expressions
- Recursive descent parser for math evaluation
- Casting views (`(MaterialButton) v`)
- Handling errors (division by zero, syntax errors)
- Distinguishing whole numbers from decimals

## Files

| File | Purpose |
|---|---|
| `MainActivity.java` | App logic + expression parser |
| `res/layout/activity_main.xml` | Screen design (display + button grid) |
| `res/values/colors.xml` | Color palette |
| `res/values/strings.xml` | App name |
| `AndroidManifest.xml` | App declaration |
