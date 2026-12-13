# Personal Library Manager

**Name:** Ana Micaela Gelig  
**Section:** G8  

---

## Description & Features
Personal Library Manager is a desktop Java Swing application for organizing, tracking, and managing a collection of books and magazines.

- **View & Sort:** Displays all library items in a sortable `JTable` showing ID, title, author/issue details, publication year, genre/type, and availability status.
- **Add & Edit:** Allows adding new books and magazines with input validation and editing existing item details.
- **Delete:** Removes selected items from the collection with a confirmation prompt.
- **Search:** Filters the table dynamically by matching title or author keywords.
- **Borrow & Return:** Tracks availability status and borrower names while preventing invalid borrow or return actions.
- **Item Details:** Double-clicking any row opens a detail dialog displaying type-specific information.

---

## How to Run
1. Open the `LibraryManager` project folder in IntelliJ IDEA (with **JDK 17** or newer configured).
2. In the Project sidebar, navigate to `src/com/library/Main.java`.
3. Click the green **Run** play button next to the `main` method to launch the application window.

---

## Application Screenshot
![Personal Library Manager Screenshot](docs/screenshot.png)

---
## UML Class Diagram
![UML Class Diagram](docs/uml.png)
---

## Reflection
Building the Personal Library Manager project was honestly a really rewarding experience because it finally helped me connect the object-oriented concepts we learned in class to an actual working desktop program. Looking back, the hardest part of the project was getting all the Java Swing components to cooperate—especially making sure the `JTable` updated properly every time I added, edited, deleted, or searched for an item. Figuring out user input validation, like stopping invalid publication years or making sure someone couldn't borrow an item that was already checked out, also took a lot of trial and error and debugging. On top of the coding itself, learning how to manage my Git commits and clean up my commit history showed me how much easier life gets when you save your progress step by step instead of trying to fix everything right before the deadline.

Working through this project also showed me why organizing code into separate packages (`model`, `service`, and `ui`) actually matters in real programs. Keeping the `Library` logic separate from `MainFrame` saved me a lot of headaches because I could fix UI glitches without accidentally breaking how items were being stored or searched in the background.

I also got to see how all the main OOP principles fit together in one codebase instead of just seeing them as textbook definitions:
- **Encapsulation:** I kept fields like `id`, `title`, `author`, `borrowed`, and `borrower` private inside `LibraryItem`, `Book`, and `Magazine`, and only allowed access through getters, setters, and specific borrow/return methods so data wouldn't get messed up accidentally.
- **Abstraction:** Making `LibraryItem` an abstract class let me define shared attributes and an abstract `getDetails()` method while preventing anyone from creating a generic, incomplete library item.
- **Inheritance:** Having `Book` and `Magazine` extend `LibraryItem` saved me from rewriting the same base fields over and over, while still letting each subclass handle its own unique properties like `genre` and `issueNumber`.
- **Interfaces:** Implementing the `Borrowable` interface gave my classes a clear rulebook to follow for `borrow(String)` and `returnItem()` behavior.
- **Polymorphism:** This really clicked for me when using an `ArrayList<LibraryItem>` in `Library` and handling double-clicks in `MainFrame`—calling `item.getDetails()` automatically knew whether to display book or magazine details at runtime without needing messy `if-else` checks.
