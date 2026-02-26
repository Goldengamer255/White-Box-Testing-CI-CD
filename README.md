# Distance & Level System — Java Unit WhiteBox/Blackbox Testing Project 🧪

A Java project demonstrating software testing principles through Black-Box and White-Box testing of a Distance System, Level System, and Unit Converter. Built to validate boundary conditions, exception handling, dependency injection, and equivalence partitioning.

---

> ⚠️ **This repository contains the source code and tests for a software testing project.** The focus is on test design methodology rather than application functionality.

---

## 🚀 Features

- **DistanceSystem** — manages distance (1–10) and degrees with input validation and default fallback
- **LevelSystem** — maps levels 1–6 to programming concepts with custom exception handling
- **UnitConverter** — converts meters to centimeters via dependency injection
- **InvalidLevelException** — custom `RuntimeException` for out-of-range level inputs
- **Dependency Injection** — `UnitConverter` is injected into `DistanceSystem` for testability

---

## 🛠️ Tech Stack

- Java
- JUnit (Unit Testing)
- Mockito (Mocking for dependency injection tests)
- Black-Box Testing
- White-Box Testing

---

## 📂 Project Structure

```
├── src/
│   ├── main/java/nz/ac/auckland/se283/
│   │   ├── DistanceSystem.java           # Distance/degrees manager with validation
│   │   ├── LevelSystem.java              # Level-to-concept mapper with exception handling
│   │   ├── UnitConverter.java            # Meters to centimeters converter
│   │   └── InvalidLevelException.java    # Custom exception for invalid levels
│   └── test/java/nz/ac/auckland/se283/
│       ├── DistanceSystemBlackBoxTest.java   # Black-box tests for DistanceSystem
│       ├── DistanceSystemWhiteBoxTest.java   # White-box tests for DistanceSystem
│       ├── LevelSystemBlackBoxTest.java      # Black-box tests for LevelSystem
│       └── LevelSystemWhiteBoxTest.java      # White-box tests for LevelSystem
└── README.md
```

---

## 🔬 Testing Methodology

### Black-Box Testing
Tests written purely based on **expected input/output behaviour** without knowledge of internal implementation. Focuses on:
- **Equivalence Partitioning** — valid and invalid input ranges
- **Boundary Value Analysis** — testing at and around boundary values (e.g. distance = 1, 10, 0, 11)
- **Exception Testing** — verifying `InvalidLevelException` is thrown for levels outside 1–6

### White-Box Testing
Tests written with **full knowledge of internal code paths**. Focuses on:
- **Branch Coverage** — ensuring every `if/else` branch is exercised
- **Path Coverage** — covering all logical paths through nested loops in `checkIfDifferent()`
- **Dependency Injection Testing** — mocking `UnitConverter` to isolate `DistanceSystem` logic

---

## 📋 Classes Under Test

### DistanceSystem

| Constructor | Behaviour |
|---|---|
| `DistanceSystem()` | Default: distance = 5, degrees = 0 |
| `DistanceSystem(int distance, int degrees)` | Validates distance 1–10, defaults to 5 if invalid |
| `DistanceSystem(UnitConverter uc)` | Dependency injection constructor |
| `DistanceSystem(int, int, UnitConverter)` | Full constructor with validation + injection |

| Method | Description |
|---|---|
| `getDistance()` | Returns current distance value |
| `getDegrees()` | Returns current degrees value |
| `metersToCentimeters(double)` | Delegates to injected UnitConverter |

**Boundary Values to Test:**

| Input | Expected Distance |
|---|---|
| distance = 0 | 5 (default) |
| distance = 1 | 1 (valid) |
| distance = 5 | 5 (valid) |
| distance = 10 | 10 (valid) |
| distance = 11 | 5 (default) |

---

### LevelSystem

| Method | Description |
|---|---|
| `getConceptForLevel(int level)` | Returns concept string for levels 1–6, throws `InvalidLevelException` otherwise |
| `getAllConcepts()` | Returns all 6 concepts as a comma-separated string |
| `checkIfDifferent()` | Returns true if all 6 concepts are unique |

**Level Mappings:**

| Level | Concept |
|---|---|
| 1 | Variables |
| 2 | Operators |
| 3 | Conditional_Statements |
| 4 | Loops |
| 5 | Methods |
| 6 | Arrays_and_ArrayLists |

**Boundary Values to Test:**

| Input | Expected Behaviour |
|---|---|
| level = 0 | Throws `InvalidLevelException` |
| level = 1 | Returns "Variables" |
| level = 6 | Returns "Arrays_and_ArrayLists" |
| level = 7 | Throws `InvalidLevelException` |

---

### UnitConverter

| Method | Description |
|---|---|
| `metersToCentimetersCalculate(double meters)` | Returns meters × 100 |

| Input | Expected Output |
|---|---|
| 1.0 | 100.0 |
| 0.5 | 50.0 |
| 0.0 | 0.0 |

---

## 🏃 How to Run

1. Clone the repository:
```bash
git clone https://github.com/YOURUSERNAME/distance-level-system-tests.git
```

2. Run all tests:
```bash
./mvnw test
```

3. Run a specific test class:
```bash
./mvnw test -Dtest=DistanceSystemBlackBoxTest
./mvnw test -Dtest=LevelSystemWhiteBoxTest
```

---

## 🎓 What I Learned

- Designing test suites using equivalence partitioning and boundary value analysis
- Differentiating black-box vs white-box testing strategies and when to apply each
- Writing dependency injection-based tests using Mockito to isolate unit behaviour
- Achieving branch and path coverage through systematic white-box test design
- Handling and testing custom exceptions in Java

---

## 📬 Contact

**Tanush Panuganti**
- GitHub: [Goldengamer255](https://github.com/Goldengamer255)
- LinkedIn: [tanush-panuganti](https://linkedin.com/in/tanush-panuganti)
- Email: tanush.panu@gmail.com
