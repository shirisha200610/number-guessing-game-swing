# 🎯 Number Guessing Game — Java Swing GUI

A GUI number guessing game built with **Java Swing** — matches Task 2's exact spec.

---

## ✅ Feature checklist (Task 2)

- [x] Random number generated at the start of each round (`java.util.Random`)
- [x] Guess entered via `JTextField` (Enter key also submits)
- [x] "Too High!" / "Too Low!" / "Correct!" feedback after every guess
- [x] Attempt counter visible at all times ("Attempt X of Y")
- [x] Maximum attempts limit — "You Lost!" message reveals the number when exceeded
- [x] "Play Again" button after each round (same difficulty, one click)
- [x] Score tracking across rounds — persistent "Score History" panel on the right, e.g. *"Round 3 - guessed in 4 attempts (Medium)"*
- [x] **Bonus:** Difficulty levels — Easy (1-50, 10 attempts), Medium (1-100, 7 attempts), Hard (1-200, 5 attempts)

---

## 🛠️ Tech Stack

Java Swing only — `JFrame`, `CardLayout`, `JTextField`, `JButton`, `JList`. No database, no external dependencies.

---

## 📂 Project Structure

```
number-guessing-swing/
├── pom.xml
└── src/main/java/com/guessgame/
    ├── Main.java              Entry point
    ├── model/
    │   └── Difficulty.java    Easy/Medium/Hard enum (range + max attempts)
    └── ui/
        ├── MainFrame.java     CardLayout container + score-history sidebar
        ├── DifficultyPanel.java  Difficulty selection screen
        └── GamePanel.java     Guess input, feedback, attempts, round-end controls
```

---

## 🚀 How to Run

```bash
cd number-guessing-swing
mvn clean package
java -jar target\number-guessing-swing.jar
```

No database or extra setup needed — this one has zero external dependencies, so `mvn clean package` should be fast even offline once the base Maven plugins are cached.

---

## 🖱️ Using the App

1. **Choose a difficulty** — Easy / Medium / Hard.
2. **Guess** a number in the shown range, using the text field (press Enter or click **Guess**).
3. After each guess you'll see **Too High!**, **Too Low!**, or **Correct!**, and the attempt counter updates.
4. Run out of attempts → **"You Lost!"** message reveals the secret number.
5. Guess correctly → win message with your attempt count.
6. Either way, click **Play Again (Same Difficulty)** to go again instantly, or **Change Difficulty** to pick a new one.
7. The **Score History** panel on the right keeps a running list of every round you've played this session.

---

## 📝 Notes on Design Decisions

- **No persistence** — score history is in-memory for the current run only, per the spec's "across multiple rounds" (a single play session), not saved to disk. Add a small SQLite table if you want history to survive restarts.
- **Difficulty is remembered on "Play Again"** so replaying doesn't force you back through the difficulty picker every round.
- **Input validation** — non-numeric input or a guess outside the valid range shows an inline orange message and does **not** consume an attempt, so mistakes aren't penalized.
