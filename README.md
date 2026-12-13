# Personal Library Manager

**Name:** Jefferson Reynan M. Jayme
**Section:** _add your section_

## Features

- View books and magazines in a sortable table
- See total, available, and borrowed item counts in the dashboard
- Add books; edit and delete any item
- Search by title or author
- Borrow and return items
- Double-click a row to see its details
- Save and load from the File menu (`library.txt`)
- Input validation with error messages

## How to Run

1. Open the project in IntelliJ IDEA with JDK 17 or newer.
2. Make sure `src` is marked as Sources Root.
3. Run `com.library.Main`.

## Screenshots

Main application window with the sample library items.

![Main application window](docs/main-window.png)

Borrowing an item prompts for the borrower's name.

![Borrower name prompt](docs/borrow-prompt.png)

Confirming before deleting a selected item.

![Delete confirmation](docs/delete-confirmation.png)

An error appears when trying to return an item that is not borrowed.

![Return error](docs/return-error.png)

Trying to delete without selecting a row displays a validation message.

![Selection required message](docs/selection-error.png)

## UML Class Diagram

![UML class diagram](docs/uml.png)

## Reflection

# Reflection on Java Swing Personal Library Manager

Creating the Personal Library Manager using Java Swing was a valuable experience because it allowed me to apply the programming concepts I learned in class to an actual application. Through this project, I was able to understand how different parts of a Java program work together to create a functional system. It also helped me improve my understanding of Object-Oriented Programming, especially inheritance, abstraction, encapsulation, and polymorphism.

One of the things I learned from this project was how to organize a program into different classes based on their responsibilities. The LibraryItem abstract class serves as the foundation for both Book and Magazine, while the Library class handles the main operations such as adding, updating, removing, searching, borrowing, and returning items. I also learned how to use an ArrayList to store and manage multiple objects. Working with Java Swing helped me understand how graphical user interfaces work, particularly how buttons, text fields, tables, and other components interact with the program through event listeners.

Although the project was challenging, especially when connecting the graphical interface to the backend logic and handling different types of library items, it gave me a better understanding of how to approach programming problems. Implementing the save and load features also helped me learn more about file handling and how data can be stored and retrieved instead of disappearing when the application closes.

Overall, this project improved both my programming knowledge and problem-solving skills. It taught me that creating an application is not only about writing code but also about planning, organizing, testing, and making sure that every feature works properly. I still have more to learn, but this project gave me more confidence in using Java and applying Object-Oriented Programming concepts. It also helped me appreciate how the concepts discussed in class can be used to develop practical applications.
