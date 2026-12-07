# Campus Resource Manager

An object-oriented campus library and study room management system built with **Java 27**, **Maven**, and **JUnit 5**. Designed with a clean layered architecture (`Model`, `Repository`, `Service`, `Exception`) to enforce domain business rules.

## Key Features & OOP Architecture

* **User Hierarchy (`Abstraction` & `Inheritance`):**
  * Abstract `User` base class with strict encapsulation and input validation.
  * `Student` (max 3 active borrows, 14-day duration) and `AcademicStaff` (max 10 active borrows, 30-day duration).
* **Resource & Capability Design (`Interfaces` & `Polymorphism`):**
  * Abstract `LibraryResource` base class extended by `Book` and `StudyRoom`.
  * Decoupled behaviors via `Borrowable` and `Reservable` interfaces.
* **In-Memory Persistence (`Repository Pattern`):**
  * Fast $O(1)$ lookup using `HashMap` in `UserRepository` and `ResourceRepository`.
* **Domain Exception Handling:**
  * Custom unchecked exceptions: `MaxLimitExceededException`, `ResourceNotAvailableException`, and `ResourceNotFoundException`.

## Project Structure

```text
campus-resource-manager/
├── src/
│   ├── main/java/
│   │   ├── com/hakarakurt/campus/resource/manager/
│   │   │   └── CampusResourceManager.java
│   │   ├── model/          # User, Student, AcademicStaff, LibraryResource, Book, StudyRoom, Borrowable, Reservable
│   │   ├── repository/     # UserRepository, ResourceRepository
│   │   ├── service/        # LibraryService
│   │   └── exception/      # Custom domain exceptions
│   └── test/java/
│       └── service/        # LibraryServiceTest (JUnit 5)
├── docs/                   # Screenshots & architecture notes
└── pom.xml
```

## Sample Output & Test Results

### Console Demo Output
![Demo Output](docs/demo-output.png)

### JUnit 5 Unit Tests
![Test Results](docs/test-results.png)

## How to Run

```bash
# Compile and run unit tests
mvn test

# Run the main demo application
mvn compile exec:java "-Dexec.mainClass=com.hakarakurt.campus.resource.manager.CampusResourceManager"
