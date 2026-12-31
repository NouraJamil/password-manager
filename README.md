# Password Manager

A desktop application for saving website login details, built with **Java** and **JavaFX**.

![Password Manager screenshot](docs/screenshot.png)

## Features

- **Add entries:** save a website, username, password, and an optional note
- **Password strength checker:** rates the password as **Weak**, **Medium**, or **Strong** while you type, with a matching color
- **Delete entries:** remove the selected entry from the saved list
- **Clear form:** reset all input fields with one click
- **Input validation:** shows a message if a required field is empty

## How the strength checker works

The password earns one point for each rule it meets:

| Rule | Point |
|---|---|
| At least 8 characters | +1 |
| Contains an uppercase letter | +1 |
| Contains a digit | +1 |
| Contains a symbol (e.g. `! @ #`) | +1 |

**0–1 points → Weak · 2–3 points → Medium · 4 points → Strong**

## Project structure

```
src/
├── password/manager/
│   ├── Password.java          # Model class: website, username, password, note
│   └── PasswordManager.java   # JavaFX UI and app logic
└── images/
    └── PasswordManager.PNG    # App icon
```

## Built with

- Java
- JavaFX
- NetBeans

## How to run

1. Open the project in **NetBeans** (with JavaFX support).
2. Run the project (**F6**).

## Future improvements

- Save entries to a file or database so they stay after the app closes
- Encrypt stored passwords
- Add a password generator and a show/hide password option
