# CARE Project - Quick Reference for Presentation

## Elevator Pitch (30 seconds)
"This is a tournament management game demonstrating OOP principles. It uses a three-layer architecture: UI layer (GameUI/GameGUI), business logic layer (Tournament implementing CARE interface), and domain model (Champion hierarchy, Challenge). The design emphasizes polymorphism, the Façade pattern, and extensibility."

---

## Architecture at a Glance

```
┌─────────────┐
│   App.java  │  ← Entry point, launches UI
└──────┬──────┘
       │
       ├──→ GameUI.java (Console) ──┐
       │                              │
       └──→ GameGUI.java (Swing) ────┼──→ Tournament.java (implements CARE)
                                      │         │
                                      │         ├──→ Champion (abstract)
                                      │         │      ├── WarriorChampion
                                      │         │      ├── MysticChampion
                                      │         │      ├── DiplomatChampion
                                      │         │      ├── BeastChampion
                                      │         │      └── RogueChampion
                                      │         │
                                      │         └──→ Challenge (value object)
                                      │
                                      └──→ Enums: ChallengeType, ChampionState
```

---

## Key Points to Mention

### 1. **Interface-Based Design**
- `CARE` interface defines the contract
- `Tournament` implements it
- UI depends on interface, not implementation

### 2. **Inheritance & Polymorphism**
- `Champion` is abstract base class
- 5 subclasses with different power calculations
- `getEffectivePower()` demonstrates polymorphism

### 3. **Design Patterns**
- **Façade:** Tournament simplifies complex interactions
- **Strategy:** Each champion has different power strategy
- **Value Object:** Challenge is immutable

### 4. **State Management**
- Champions have lifecycle: RESERVE → TEAM → (DEFEATED/RETIRED)
- Treasury tracks game economy
- Log maintains action history

### 5. **Extensibility**
- Add new champion: extend Champion, implement getEffectivePower()
- Add new challenge type: add to ChallengeType enum
- UI can be swapped without changing business logic

---

## Code Flow Example

**User wants to meet a challenge:**
1. `GameUI` calls `tournament.meetChallenge(1)`
2. `Tournament` finds first suitable champion in team
3. Calls `champion.getEffectivePower(challenge)` ← **Polymorphism**
4. Compares power vs difficulty
5. Updates treasury and champion state
6. Returns result code to UI

---

## File Responsibilities

| File | Purpose |
|------|---------|
| `App.java` | Entry point, argument parsing |
| `CARE.java` | Interface contract |
| `Tournament.java` | Main business logic (Façade) |
| `Champion.java` | Abstract base class |
| `*Champion.java` | Concrete champion types |
| `Challenge.java` | Immutable value object |
| `GameUI.java` | Console interface |
| `GameGUI.java` | GUI interface |

---

## Technical Highlights

✅ **Separation of Concerns:** UI, business logic, domain model separated  
✅ **Polymorphism:** Different champions calculate power differently  
✅ **Encapsulation:** Internal state protected, clean public API  
✅ **Extensibility:** Easy to add new champion types  
✅ **Persistence:** Java serialization for save/load  
✅ **Immutability:** Challenge and specialties are immutable  

---

## One-Liner Explanations

- **Why abstract Champion?** Shared code + required specialization
- **Why Façade?** Simplifies complex subsystem interactions
- **Why interface?** Loose coupling, allows future implementations
- **Why LinkedHashMap?** Preserves insertion order for display
- **Why enums?** Type-safe, prevents invalid states

---

## Demo Flow (What to Show)

1. **Start:** Show App.java entry point
2. **Architecture:** Show CARE interface → Tournament implementation
3. **Inheritance:** Show Champion abstract class → WarriorChampion example
4. **Polymorphism:** Show getEffectivePower() in different subclasses
5. **State Management:** Show ChampionState enum and transitions
6. **Persistence:** Show saveGame()/loadGame() methods

---

## Common Questions

**Q: What's the main design pattern?**  
A: Façade pattern - Tournament simplifies access to champions, challenges, and game state.

**Q: How is polymorphism used?**  
A: Each Champion subclass implements getEffectivePower() differently, but Tournament calls it uniformly.

**Q: How do you add a new champion type?**  
A: Extend Champion, implement getEffectivePower(), add to Tournament.setupChampions().

**Q: Why is Challenge final?**  
A: It's a value object - immutable, equality by value, not identity.

