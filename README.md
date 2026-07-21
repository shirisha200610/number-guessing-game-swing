<div align="center">

# 🎯 Number Guessing Game
### Java Swing GUI Application

A desktop number guessing game built with **Java Swing**, featuring difficulty levels, attempt tracking, and persistent round-by-round score history.

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-4B8BBE?style=for-the-badge)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)

</div>

---

## 📖 Table of Contents

1. [Overview](#-overview)
2. [Features](#-features)
3. [Tech Stack](#️-tech-stack)
4. [Prerequisites](#-prerequisites)
5. [Getting Started](#-getting-started)
6. [How to Play](#-how-to-play)
7. [Project Structure](#-project-structure)
8. [Design Decisions](#-design-decisions)
9. [Roadmap](#-roadmap)
10. [License](#-license)

---

## 📌 Overview

Number Guessing Game is a lightweight Swing desktop application where the system generates a random number within a chosen range, and the player attempts to guess it within a limited number of attempts — receiving "Too High" / "Too Low" feedback after every try. It supports three difficulty tiers, tracks attempts in real time, and keeps a running score history across multiple rounds in the same session.

---

## ✨ Features

| | Feature | Description |
|---|---|---|
| 🎲 | **Random Number Generation** | A fresh target number is generated at the start of every round using `java.util.Random` |
| ⌨️ | **Guess Input** | Enter a guess via a text field; Enter key or button both submit |
| 🔼🔽 | **Instant Feedback** | "Too High!", "Too Low!", or "Correct!" shown after every guess |
| 🔢 | **Attempt Counter** | Always visible, e.g. "Attempt 3 of 7" |
| ⛔ | **Attempt Limit** | Game ends with a "You Lost!" message and reveals the number if the limit is reached |
| 🔁 | **Play Again** | One-click restart with the same difficulty |
| 🏆 | **Score History** | Persistent sidebar logs every round played this session |
| 🎚️ | **Difficulty Levels** | Easy, Medium, and Hard, each with its own range and attempt limit |

---

## 🛠️ Tech Stack

<table>
<tr>
<td valign="top" width="50%">

**GUI**
- Java Swing
- `CardLayout` (screen switching)
- `JFrame`, `JTextField`, `JButton`, `JList`

</td>
<td valign="top" width="50%">

**Core Logic**
- `java.util.Random`
- Enum-based difficulty configuration
- No database or external dependencies

</td>
</tr>
</table>

---

## ✅ Prerequisites

| Tool | Purpose |
|---|---|
| Java 17+ | Runs the application |
| Maven 3.8+ | Builds the project |

---

## 🚀 Getting Started

### 1. Clone or extract the project
```bash
cd number-guessing-swing
```

### 2. Build
```bash
mvn clean package
```

### 3. Run
```bash
java -jar target/number-guessing-swing.jar
```

No database setup, no configuration files — the game runs immediately.

---

## 🎮 How to Play

1. **Choose a difficulty** — Easy (1–50, 10 attempts), Medium (1–100, 7 attempts), or Hard (1–200, 5 attempts).
2. **Enter a guess** in the text field and submit (Enter key or Guess button).
3. Read the feedback — **Too High**, **Too Low**, or **Correct** — and try again if needed.
4. **Win** by guessing correctly within the attempt limit, or **lose** if you run out — either way, the result and the secret number (on a loss) are shown immediately.
5. Click **Play Again** to retry the same difficulty, or **Change Difficulty** to pick a new one.
6. Check the **Score History** panel on the right at any time to review every round played this session.

---

## 📂 Project Structure

```
number-guessing-swing/
├── pom.xml
└── src/main/java/com/guessgame/
    ├── Main.java                 Application entry point
    ├── model/
    │   └── Difficulty.java       Easy / Medium / Hard configuration
    └── ui/
        ├── MainFrame.java        CardLayout container + score history sidebar
        ├── DifficultyPanel.java  Difficulty selection screen
        └── GamePanel.java        Core gameplay: input, feedback, attempts, round-end
```

---

## 📝 Design Decisions

- **In-memory score history** — round results are tracked for the current session only, not persisted to disk, keeping the app dependency-free.
- **Difficulty retention** — "Play Again" reuses the last-selected difficulty so replaying doesn't require reselecting it each round.
- **Non-penalizing validation** — invalid input (non-numeric or out-of-range guesses) shows an inline message without consuming an attempt.

---

## 🗺️ Roadmap

- [ ] Persist score history across sessions (e.g. local file or SQLite)
- [ ] Add a leaderboard / best-attempt tracker per difficulty
- [ ] Sound effects and win/lose animations
- [ ] Configurable custom ranges beyond the three preset difficulties

---

## 📄 License

This project is developed for educational and learning purposes.

<div align="center">
<sub>Built with Java Swing.</sub>
</div>
