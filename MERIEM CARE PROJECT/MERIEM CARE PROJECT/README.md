## CARE Prototype

This IntelliJ/VS Code compatible project implements a simplified version of the Championship at Rare Earth (CARE) game.  
The focus is on object-oriented design, test-first development, maintainability, and extensibility.

### Key Components
- `CARE` – the assessment-provided interface that Tournament must implement.
- `Tournament` – façade implementing gameplay logic, persistence, and challenge/champion management.
- Supplier classes (`Champion`, subclasses, `Challenge`, enums) – encapsulate domain rules and support reuse.
- `GameUI` & `GameGUI` – console and Swing-based UIs for manual evaluation and demos.
- `CareTestSuite` plus `docs/TestPlan.md` – regression harness and documented manual test plan.

### Running
```bash
# Console UI
java App

# GUI mode
java App --gui

# Lightweight regression tests (enable assertions with -ea)
java -ea CareTestSuite
```

### Persistence
Use GameUI options 9 & 10 to save/load serialized tournament snapshots.  
Challenges can also be loaded from `src/challengesAM.txt` via the alternate Tournament constructor.
