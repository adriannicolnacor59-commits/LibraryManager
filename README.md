# Personal Library Manager

**Student:** Adrian Nicol Nacor  
**Section:** CSIT227 G8  
**Project:** Personal Library Manager

## Project Description

Personal Library Manager is a Java desktop application for organizing a small personal collection of books and magazines. It uses a Swing graphical user interface and a table to display library items. Users can add books, edit and delete selected items, search by title or author, and view all items. Books can also be borrowed and returned, while magazines are displayed as reference-only items.

## Object-Oriented Programming Concepts

- **Abstraction:** `LibraryItem` is an abstract base class that defines shared information and the `getDetails()` method.
- **Inheritance:** `Book` and `Magazine` extend `LibraryItem` and reuse its common fields and methods.
- **Encapsulation:** Fields are private and are accessed or changed through methods such as getters and setters.
- **Polymorphism:** The application stores different item types in an `ArrayList<LibraryItem>` and calls overridden methods through the parent type.
- **Interface:** `Borrowable` defines the operations required for borrowing and returning. `Book` implements this interface.

## Project Structure

```text
src/
└── com/library/
    ├── Main.java
    ├── model/
    │   ├── LibraryItem.java
    │   ├── Borrowable.java
    │   ├── Book.java
    │   └── Magazine.java
    ├── service/
    │   └── Library.java
    └── ui/
        └── MainFrame.java
```

## Requirements

- Java Development Kit (JDK) 17 or a compatible newer JDK
- IntelliJ IDEA or another Java IDE

## How to Run

1. Open the `LibraryManager` project in IntelliJ IDEA.
2. Make sure the project SDK is set to JDK 17 or a compatible newer version.
3. Open `src/com/library/Main.java`.
4. Run the `main` method.
5. The Personal Library Manager window should appear.

## Application Screenshot

Add a clean screenshot of the running application to `screenshots/application.png`, then keep the image in this folder before submitting. The screenshot should show the main application window and its table.

![Personal Library Manager application screenshot](screenshots/application.png)

## UML Class Diagram

![Personal Library Manager UML class diagram](uml.png)

## Reflection

See [REFLECTION.md](REFLECTION.md).

## Notes

The current application stores items in memory while it is running. Items added during a session are not saved permanently after the application closes unless file or database persistence is added.
