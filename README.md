# SMaRT — Student Management and Record Tracker

SMaRT is a text-based Java application for managing student records. It is being built as the individual project for COMP 8020SEF.

## Current status

**In active development and not yet runnable.** The next fixes and remaining work are tracked in [docs/PROGRESS.md](docs/PROGRESS.md).

## Documentation

- [Project plan](docs/PROJECT_PLAN.md) — assignment constraints, scope, priorities, timeline, and submission checklist.
- [Design](docs/DESIGN.md) — target class structure, data model, menu rules, and design decisions.
- [Progress](docs/PROGRESS.md) — current status, blockers, next actions, tests, and progress history.

## Build and run

From the repository root:

```powershell
javac -Xlint:all *.java
java SMaRT
```

The project currently uses the default Java package, so all source files must stay in the repository root and be compiled together. Classes in the same package do not need to import one another.

## Source files

| File | Role |
|---|---|
| `SMaRT.java` | Program entry point and, in the target design, the console menu. |
| `Student.java` | Student data, required identity details, and tuition calculation. |
| `StudentManager.java` | The student collection and record-management operations. |

## Data and privacy

Use fictional student records in development, demos, and screenshots. Do not commit or display real identity documents, passport numbers, or other personal data.

## Deadline

The assignment is due on **21 December 2026 (Monday)**.
