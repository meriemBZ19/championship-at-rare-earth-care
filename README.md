[README_CARE.md](https://github.com/user-attachments/files/36201894/README_CARE.md)
# Championship at Rare Earth (CARE)

A Java-based tournament management game in which the player takes the role of a **Vizier**. Recruit champions, manage the royal treasury, and send your team to face challenges across different categories.

The project was developed to demonstrate core **Object-Oriented Programming (OOP)** concepts, with both a command-line interface and a graphical user interface built using Java Swing.

## Features

- **Champion management** – view available champions, recruit them, inspect their details, and retire active team members.
- **Treasury management** – manage funds when recruiting champions and receiving challenge rewards or penalties.
- **Challenge system** – attempt challenges across Mystic, Martial, Political, Wild, and Trial categories.
- **Champion specialisation** – different champion subclasses calculate their effective power according to their abilities.
- **Two interfaces** – play through the menu-driven console interface or the Java Swing GUI.
- **Save and load** – save and restore tournament state using Java object serialization through the console interface.
- **Challenge data loading** – the `Tournament` class supports loading challenge definitions from a text file, with default challenges used if loading fails.
- **Basic regression tests** – a lightweight test suite checks selected tournament operations.

## Technologies

- Java (JDK 17 or later recommended)
- Java Swing (GUI)
- Java Object Serialization (save/load)
- IntelliJ IDEA or Visual Studio Code (optional development environments)

## Project Structure

```text
CARE-Project/
├── src/
│   ├── App.java
│   ├── CARE.java
│   ├── Tournament.java
│   ├── Champion.java
│   ├── WarriorChampion.java
│   ├── MysticChampion.java
│   ├── DiplomatChampion.java
│   ├── BeastChampion.java
│   ├── RogueChampion.java
│   ├── Challenge.java
│   ├── ChallengeType.java
│   ├── ChampionState.java
│   ├── GameUI.java
│   ├── GameGUI.java
│   ├── Teamwork.java
│   ├── CareTestSuite.java
│   └── challengesAM.txt
├── docs/
│   └── TestPlan.md
├── CODE_STRUCTURE_EXPLANATION.md
├── QUICK_REFERENCE.md
└── README.md
```

## Architecture

The application uses an MVC-style separation of responsibilities:

| Layer | Main classes | Responsibility |
|---|---|---|
| Model | `Champion`, champion subclasses, `Challenge`, `ChallengeType`, `ChampionState` | Represents champions, challenges, categories, and champion states. |
| Controller | `Tournament`, `CARE` | Implements the game rules and manages the tournament state, treasury, recruitment, challenges, and persistence. |
| View | `GameUI`, `GameGUI` | Provides console and graphical interfaces for player interaction. |

### Object-Oriented Programming Concepts

- **Abstraction:** `Champion` is an abstract base class, and `CARE` defines the operations exposed by the tournament system.
- **Inheritance:** `WarriorChampion`, `MysticChampion`, `DiplomatChampion`, `BeastChampion`, and `RogueChampion` extend `Champion`.
- **Polymorphism:** each champion type implements its own `getEffectivePower()` calculation.
- **Encapsulation:** champion and challenge data are managed through classes and methods.
- **Enums:** `ChallengeType` and `ChampionState` represent challenge categories and champion lifecycle states.

## Getting Started

### Prerequisites

Install **JDK 17 or later** and make sure `java` and `javac` are available from your terminal.

Check your Java installation:

```bash
java -version
javac -version
```

### Compile the Project

Open a terminal in the project root directory (the directory containing `src`) and run:

```bash
javac -d out src/*.java
```

This compiles the Java source files and places the generated class files in the `out` directory.

### Run the Console Version

```bash
java -cp out App
```

Enter the Vizier's name when prompted, then use the numbered menu to manage champions and challenges.

### Run the Graphical Version

```bash
java -cp out App --gui
```

You can also provide a Vizier name:

```bash
java -cp out App --gui Meriem
```

The graphical interface opens in a separate window.

## Running the Tests

Compile the project first, then run the lightweight regression test suite with assertions enabled:

```bash
java -ea -cp out CareTestSuite
```

A successful run prints:

```text
All lightweight tests passed.
```

The project also includes a manual test plan in [`docs/TestPlan.md`](docs/TestPlan.md).

## How to Play

1. Start the console or graphical version.
2. View the available champions and their entry costs.
3. Recruit champions while keeping an eye on your treasury.
4. Review your active team and champion details.
5. Choose a challenge and attempt it with an eligible champion.
6. Earn rewards for successful challenges or manage the consequences of defeat.
7. In the console version, use the save and load menu options to preserve or restore progress.

## Documentation

- [`CODE_STRUCTURE_EXPLANATION.md`](CODE_STRUCTURE_EXPLANATION.md) – overview of the code structure, architecture, classes, and design principles.
- [`QUICK_REFERENCE.md`](QUICK_REFERENCE.md) – quick project reference.
- [`docs/TestPlan.md`](docs/TestPlan.md) – manual test scenarios and expected results.

## Author

**Meriem Boudebza**  BSc Computer Science (AI), SEGi University / University of Hertfordshire

## Project Note

This project was created as part of the *Principles and Practices of Large-Scale Programming (5COM2005)* coursework.
