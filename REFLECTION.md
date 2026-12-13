# Project Reflection

Developing the Personal Library Manager helped me understand how object-oriented programming can be used to build a practical Java application. The project is designed to organize books and magazines in one place. Through the graphical interface, a user can add, edit, delete, and search for library items. A user can also borrow and return books.

One important concept I applied was **abstraction**. I created an abstract class called `LibraryItem` to hold the common information shared by books and magazines, such as their ID, title, and publication year. This avoids repeating the same fields in different classes. I used **inheritance** when `Book` and `Magazine` extended `LibraryItem`. Both classes received the common properties and methods while keeping their own specific information.

I also applied **encapsulation** by making the fields private and providing getters and setters to access or update them. This gives the classes control over their data and allows input validation. For example, the title cannot be empty and the publication year must be within the accepted range.

Another concept I learned was **polymorphism**. The `Library` class stores items using an `ArrayList<LibraryItem>`, which can contain both books and magazines. The program can work with them through their shared parent type while each class provides its own item details. I also used the `Borrowable` interface to define borrowing and returning operations for books.

The most challenging part was connecting the classes to the Swing interface and making sure that the buttons worked with the library data. Testing and correcting errors helped me understand how the classes depend on one another. Overall, this project improved my understanding of Java classes, inheritance, interfaces, collections, validation, and graphical user interfaces. It also taught me that organizing code carefully makes a project easier to maintain and debug.
