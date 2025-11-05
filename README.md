# GradeBook — NetBeans-ready (Maven) Project

This is a **Maven** Java project that NetBeans, IntelliJ IDEA, and VS Code can open directly.

## Open in NetBeans
1. **File → Open Project…**
2. Choose the folder `gradebook_netbeans` (the one containing `pom.xml`).
3. Right-click the project → **Run** (or use the "Play" button).

NetBeans will build with Maven and run `edu.btj.gradebook.App`.

## Run from Terminal (without IDE)
```bash
cd gradebook_netbeans
mvn -q -DskipTests package
mvn -q exec:java
```

## What it demonstrates (aligned to syllabus)
- Program structure (`App` with `main`)
- Data types, operators (average + ternary)
- Control flow (`if/else`, `switch`, input parsing with `try/catch/finally`)
- Arrays (collect marks, compute average, reverse print)
- OOP: classes/objects (`Student`), methods & constructors, overloading (`addMark` / `addMarks`)
- Polymorphism via `UndergradStudent` (strict grading)
- Interface `Gradable` to program against abstractions

Happy teaching!
