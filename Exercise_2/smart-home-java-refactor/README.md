Smart Home System (Java) - Refactored
=====================================
Features:
  - Proper package structure: com.smarthome
  - Each class in separate file following Java naming conventions.
  - Graceful long running loop using AtomicBoolean and shutdown hook (no `while(true)`).
  - Configurable via src/main/resources/config.properties
  - java.util.logging used for logging (configurable via resources/logging.properties)
  - RetryPolicy utility for transient error handling with exponential backoff.
  - Defensive programming and input validation.
Build & Run:
  javac -d out $(find src/main/java -name "*.java")
  java -cp out com.smarthome.Main
