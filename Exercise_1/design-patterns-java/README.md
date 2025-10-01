Design Patterns Demonstration (Java)
===================================
This project demonstrates six use-cases across three categories of design patterns:
  - Behavioral: Observer, Command
  - Creational: Factory Method, Builder
  - Structural: Proxy, Adapter

Project layout (one class per file) follows best practices and includes logging, defensive checks,
a long-running UI loop (no literal while(true)), and graceful shutdown.

Build & Run (simple javac/java):
  # compile
  javac -d out $(find src/main/java -name "*.java")
  # run
  java -cp out com.designpatterns.Main

Note about GitHub:
  I cannot push to GitHub from here. The zip contains a ready-to-push repository. To publish to GitHub:
    1. Unzip the archive.
    2. git init
    3. git add .
    4. git commit -m "Initial commit - design patterns demos"
    5. Create a new GitHub repo and follow instructions to push (or use 'gh' CLI).
    6. Share ONLY the GitHub repo link as requested.
