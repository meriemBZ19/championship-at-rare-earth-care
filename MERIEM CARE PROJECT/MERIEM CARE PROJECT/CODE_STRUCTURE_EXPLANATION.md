# CARE Project - Code Structure Explanation

## 1. Project Overview

The **Championship at Rare Earth (CARE)** is a Java-based game simulation that demonstrates object-oriented design principles. The project implements a tournament management system where a Vizier (player) recruits champions, manages a treasury, and faces various challenges.

**Key Design Goals:**
- Object-oriented design with clear separation of concerns
- Test-first development approach
- Maintainability and extensibility
- Interface-based architecture for loose coupling

---

## 2. Architecture Layers

The project follows a **layered architecture** with clear separation:

```
┌─────────────────────────────────────┐
│   Presentation Layer                │
│   (App, GameUI, GameGUI)            │
├─────────────────────────────────────┤
│   Business Logic Layer              │
│   (Tournament - implements CARE)   │
├─────────────────────────────────────┤
│   Domain Model Layer                │
│   (Champion, Challenge, Enums)      │
└─────────────────────────────────────┘
```

### Layer Breakdown:

1. **Presentation Layer** (`App.java`, `GameUI.java`, `GameGUI.java`)
   - Handles user interaction
   - Console and GUI interfaces
   - Delegates all business logic to Tournament

2. **Business Logic Layer** (`Tournament.java`)
   - Implements the `CARE` interface (contract)
   - Manages game state (treasury, champions, challenges)
   - Coordinates domain objects
   - Handles persistence (save/load)

3. **Domain Model Layer** (`Champion`, `Challenge`, Enums)
   - Encapsulates business rules
   - Value objects and entities
   - Reusable across different contexts

---

## 3. Core Components

### 3.1 Interface: `CARE.java`
**Purpose:** Defines the public API contract that Tournament must implement.

**Key Methods:**
- `enterChampion()` - Recruit a champion
- `retireChampion()` - Remove a champion (with refund)
- `meetChallenge()` - Attempt a challenge
- `getTreasury()` - Check treasury balance
- `viewTeam()` / `viewAvailableChampions()` - Display information
- `saveGame()` / `loadGame()` - Persistence

**Design Rationale:**
- Returns primitives/Strings to reduce coupling
- Provides a clean, stable interface for UI components
- Allows for future implementations without breaking existing code

---

### 3.2 Facade: `Tournament.java`
**Purpose:** Main controller implementing the CARE interface. Acts as the **Façade Pattern**.

**Responsibilities:**
- Manages game state (treasury, champions map, challenges map, log)
- Implements all CARE interface methods
- Handles champion recruitment logic (fee checking, state management)
- Manages challenge resolution (power calculation, win/loss logic)
- Provides persistence via Java serialization
- Initializes default champions and challenges

**Key Design Patterns:**
- **Façade Pattern:** Simplifies complex subsystem interactions
- **Strategy Pattern:** Delegates power calculation to Champion subclasses
- **Template Method:** Uses abstract Champion methods

**State Management:**
- Treasury: Starts at 800 gulden
- Champions: Stored in `LinkedHashMap<String, Champion>` (keyed by lowercase name)
- Challenges: Stored in `LinkedHashMap<Integer, Challenge>` (keyed by challenge number)
- Log: Maintains history of actions

---

### 3.3 Abstract Base Class: `Champion.java`
**Purpose:** Base class for all champion types. Demonstrates **inheritance and polymorphism**.

**Key Attributes:**
- `name`, `title`, `homeland` - Identity
- `entryFee`, `basePower` - Game mechanics
- `specialties` - Set of `ChallengeType` (immutable)
- `state` - Current `ChampionState` (RESERVE, TEAM, DEFEATED, RETIRED)

**Key Methods:**
- `getEffectivePower(Challenge)` - **Abstract method** - Each subclass implements differently
- `canAttempt(Challenge)` - Checks if champion can attempt a challenge
- `enlist()`, `retire()`, `defeat()` - State transition methods

**Design Rationale:**
- Abstract class allows shared implementation while requiring specialization
- Polymorphism enables different power calculations per champion type
- Immutable specialties set prevents external modification

---

### 3.4 Champion Subclasses

All extend `Champion` and implement `getEffectivePower()` differently:

1. **`WarriorChampion.java`**
   - Specialties: MARTIAL, TRIAL
   - Power bonus: +4 for MARTIAL, +1 for others

2. **`MysticChampion.java`**
   - Specialties: MYSTIC, TRIAL
   - Power bonus: +5 for MYSTIC, +2 for others

3. **`DiplomatChampion.java`**
   - Specialties: POLITICAL, TRIAL
   - Power bonus: +3 for POLITICAL, +1 for others

4. **`BeastChampion.java`**
   - Specialties: WILD, TRIAL
   - Power bonus: +4 for WILD, +1 for others

5. **`RogueChampion.java`**
   - Specialties: All types (flexible)
   - Power bonus: +2 for all challenges

**Polymorphism in Action:**
```java
Champion champion = new WarriorChampion(...);
int power = champion.getEffectivePower(challenge); // Calls WarriorChampion's implementation
```

---

### 3.5 Value Object: `Challenge.java`
**Purpose:** Immutable data structure representing a challenge.

**Attributes:**
- `number`, `name`, `type`, `difficulty`, `reward`, `penalty`, `description`

**Design:**
- `final` class - Cannot be subclassed
- All fields are `final` - Immutable once created
- Value object pattern - Equality based on content, not identity

---

### 3.6 Enumerations

**`ChallengeType.java`**
- Defines challenge categories: MYSTIC, MARTIAL, POLITICAL, TRIAL, WILD
- Provides `getLabel()` for formatted display

**`ChampionState.java`**
- Lifecycle states: RESERVE, TEAM, DEFEATED, RETIRED
- `isReusable()` method determines if champion can be re-entered

---

### 3.7 User Interface Components

**`App.java`** - Entry Point
- Parses command-line arguments
- Launches either console (`GameUI`) or GUI (`GameGUI`) mode
- Displays team information

**`GameUI.java`** - Console Interface
- Menu-driven console UI
- Wraps Tournament methods with user-friendly prompts
- Handles input validation and error messages

**`GameGUI.java`** - Swing GUI (if implemented)
- Graphical user interface alternative
- Same functionality as GameUI but with visual components

---

### 3.8 Utility Classes

**`Teamwork.java`**
- Stores team metadata (team name, module, members)
- Required by assignment specification
- Displayed at application start

---

## 4. Design Patterns Used

### 4.1 Façade Pattern
- **`Tournament`** acts as a façade, simplifying access to complex subsystems
- UI components only interact with Tournament, not individual domain objects

### 4.2 Strategy Pattern
- Each `Champion` subclass implements different power calculation strategies
- Tournament delegates power calculation to the champion object

### 4.3 Template Method Pattern
- `Champion.canAttempt()` uses template method - common structure, specific behavior
- Subclasses override `getEffectivePower()` while sharing base logic

### 4.4 Value Object Pattern
- `Challenge` is a value object - immutable, equality by value

### 4.5 State Pattern (Implicit)
- `ChampionState` enum manages champion lifecycle
- State transitions via `enlist()`, `retire()`, `defeat()`

---

## 5. Class Hierarchy

```
Object
  ├── Champion (abstract)
  │     ├── WarriorChampion
  │     ├── MysticChampion
  │     ├── DiplomatChampion
  │     ├── BeastChampion
  │     └── RogueChampion
  │
  ├── Challenge (final)
  │
  ├── Tournament (implements CARE, Serializable)
  │
  ├── Teamwork (final)
  │
  └── Enums
        ├── ChallengeType
        └── ChampionState
```

---

## 6. Data Flow Example: Meeting a Challenge

```
User Input (GameUI)
    ↓
tournament.meetChallenge(challengeNo)
    ↓
Tournament finds suitable champion
    ↓
champion.getEffectivePower(challenge)  [Polymorphic call]
    ↓
WarriorChampion calculates: basePower + bonus
    ↓
Tournament compares: effectivePower >= difficulty
    ↓
If win: treasury += reward
If lose: treasury -= penalty, champion.defeat()
    ↓
Return result code to UI
    ↓
Display outcome to user
```

---

## 7. Key Features

### 7.1 Champion Management
- **Recruitment:** Check availability, verify treasury, update state
- **Retirement:** Return 50% entry fee, change state to RETIRED
- **State Tracking:** RESERVE → TEAM → (DEFEATED or RETIRED)

### 7.2 Challenge Resolution
- Automatic champion selection (first suitable champion)
- Power calculation uses polymorphism (champion-specific bonuses)
- Win/loss logic updates treasury and champion state
- Special handling for game-over condition (treasury = 0, no active team)

### 7.3 Persistence
- Java serialization for save/load functionality
- Tournament implements `Serializable`
- All domain objects must be serializable (Champion, Challenge)

### 7.4 Extensibility
- Easy to add new champion types (extend Champion, implement getEffectivePower)
- Easy to add new challenge types (add to ChallengeType enum)
- UI layer independent of business logic (can swap UI implementations)

---

## 8. Testing Structure

**`CareTestSuite.java`**
- Regression test harness
- Tests core functionality
- Run with: `java -ea CareTestSuite` (assertions enabled)

**`docs/TestPlan.md`**
- Manual testing documentation
- Test scenarios and expected outcomes

---

## 9. File Organization

```
src/
├── App.java                 # Entry point
├── CARE.java                # Interface contract
├── Tournament.java          # Main business logic (Façade)
├── Champion.java            # Abstract base class
├── WarriorChampion.java     # Champion subclass
├── MysticChampion.java      # Champion subclass
├── DiplomatChampion.java    # Champion subclass
├── BeastChampion.java       # Champion subclass
├── RogueChampion.java       # Champion subclass
├── Challenge.java           # Value object
├── ChallengeType.java       # Enum
├── ChampionState.java       # Enum
├── GameUI.java              # Console UI
├── GameGUI.java            # GUI (if implemented)
├── Teamwork.java           # Team metadata
├── CareTestSuite.java      # Test harness
└── challengesAM.txt        # Challenge data file
```

---

## 10. Key Design Principles Demonstrated

1. **Separation of Concerns:** UI, business logic, and domain model are separate
2. **Single Responsibility:** Each class has one clear purpose
3. **Open/Closed Principle:** Easy to extend (new champions) without modifying existing code
4. **Dependency Inversion:** UI depends on CARE interface, not Tournament directly
5. **Encapsulation:** Internal state protected, public API well-defined
6. **Polymorphism:** Different champion types behave differently through common interface
7. **Immutability:** Challenge is immutable, Champion specialties are unmodifiable

---

## 11. How to Explain to Your Lecturer

### Start with the Big Picture:
"This is a tournament management game implementing object-oriented design principles. The architecture follows a three-layer structure: presentation, business logic, and domain model."

### Highlight Key Design Decisions:
1. **Interface-Based Design:** "The CARE interface defines the contract, allowing for loose coupling between UI and business logic."
2. **Inheritance & Polymorphism:** "Champion is an abstract base class with five concrete subclasses, each implementing different power calculation strategies."
3. **Façade Pattern:** "Tournament acts as a façade, simplifying complex interactions between champions, challenges, and game state."
4. **Extensibility:** "New champion types can be added by extending Champion without modifying existing code."

### Demonstrate Understanding:
- Show how `meetChallenge()` uses polymorphism
- Explain state management (ChampionState transitions)
- Discuss the separation between UI and business logic
- Mention testing approach (CareTestSuite)

### Technical Highlights:
- Java serialization for persistence
- Immutable value objects (Challenge)
- Enum-based state management
- Stream API usage in Tournament for filtering/sorting

---

## 12. Common Questions & Answers

**Q: Why is Champion abstract?**
A: It provides shared implementation while requiring subclasses to implement `getEffectivePower()`, enabling polymorphic behavior.

**Q: Why use LinkedHashMap instead of HashMap?**
A: Preserves insertion order, which is useful for displaying champions/challenges in a consistent order.

**Q: How does the game handle invalid inputs?**
A: Methods return error codes or false/null, and UI layer handles user-friendly error messages.

**Q: What happens if treasury goes to zero?**
A: The game checks for treasury = 0 AND no active team members, returning code 3 (rare earth defeated).

---

This structure demonstrates solid object-oriented design principles, clean architecture, and maintainable code organization.

