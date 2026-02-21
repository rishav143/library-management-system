# Library Management System (Console)

A compact, console-based Library Management System written in Java. This project is an educational demo that implements core library operations with clear separation of concerns and small, testable components.

What we are doing
- Implementing a simple domain model for a library (Book, Patron, Loan).
- Providing repository interfaces with in-memory implementations so the storage layer is replaceable.
- Implementing application services (LibraryService, LendingService) that coordinate repositories and enforce business rules.
- Using the Strategy pattern for flexible search (title / author / ISBN).
- Using the Observer pattern to notify patrons when reserved books become available.
- Exposing a straightforward interactive CLI (entry point `com.lms.Main`) so you can exercise the features manually.

Features
- Add and register books and patrons
- Search books by title, author or ISBN
- Checkout and return books with basic loan tracking
- Reserve books with a waitlist; notify next patron when a book is returned

Requirements
- Java 11+ or later
- Gradle (a Gradle wrapper is included; no global install required)

Build & run
From the project root:

```bash
./gradlew build
./gradlew run
```

The program runs as an interactive CLI. Follow on-screen prompts to add books, register patrons, search, checkout, return, and reserve.

Quick usage example
- Add a book: choose "Add Book", enter ISBN, title, author, year.
- Register a patron: choose "Register Patron", enter id, name, email.
- Checkout: choose "Checkout Book", provide ISBN and patron id.
- Return: choose "Return Book", provide ISBN and patron id — next reserver (if any) is notified.

Project layout (high level)
- `com.lms.model` — domain models (Book, Patron, Loan, BookStatus)
- `com.lms.repository` — repository interfaces + in-memory implementations
- `com.lms.service` — business services (LibraryService, LendingService)
- `com.lms.strategy` — search strategies
- `com.lms.observer` — availability notification
- `com.lms` — CLI entry point (`Main`)

Extending the project
- Swap in a persistent repository (JPA, JDBC) by implementing the repository interfaces.
- Add input validation and better CLI UX (e.g., JLine or a simple TUI).
- Add automated tests (JUnit + Mockito) for services and repositories.

Contributing
Improvements and PRs welcome. Keep changes focused and include tests where appropriate.

License
MIT
