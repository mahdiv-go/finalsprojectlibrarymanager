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

Creating the Personal Library Manager was a good learning experience for me because I was able to apply what I learned in Java, especially Object-Oriented Programming. At first, I thought the project would mainly involve creating a working program, but I realized that there were many things to consider, such as organizing the code, designing the interface, and making sure every feature works properly.

One thing I learned from this project was how to use different classes and connect them to each other. We used an abstract class called `LibraryItem`, which serves as the parent class of Book and Magazine. We also used an ArrayList to store and manage the library items. I also learned how to create a graphical user interface using Java Swing. In our application, users can add books, update or delete existing items, search for titles or authors, and borrow and return items. It also displays the total number of items, available items, and borrowed items.

One of the challenges I experienced was managing the project and making sure everything was properly connected. I also encountered a problem when uploading our project to GitHub. At first, the repository appeared empty even though I already had the project on my computer. I initially did not understand why it was happening, but I learned that saving and committing changes locally does not automatically upload them to GitHub. I had to push my local commits to the remote repository so the files would appear online. This experience taught me to pay more attention to how Git and GitHub work, especially when working with project files and version control.

Another challenge was making sure the different features of the application worked together, especially the buttons, table, and library operations. Through this, I learned the importance of checking my work and understanding errors instead of just trying random solutions.

Overall, this project helped me improve my understanding of Java and problem-solving. It taught me that programming is not just about writing code but also about finding solutions when something does not work as expected. I still have a lot to learn, but completing this project made me more confident in my programming skills.
