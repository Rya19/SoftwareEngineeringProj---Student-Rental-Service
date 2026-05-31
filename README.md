4-Person SWE Project

# Student Rental Service

A Java-based equipment rental management system designed for a student/university environment. The project models how administrators, student assistants, and students interact with a shared equipment inventory through checkout, return, and inventory management workflows.

## Overview

This project was built as an object-oriented software engineering project. It demonstrates core Java concepts such as inheritance, abstraction, encapsulation, interfaces, collections, and simple transaction tracking.

The system includes both:

- A console-based demo in `Main.java`
- A JavaFX graphical interface in `App.java`

## Features

- Add equipment to the inventory
- Remove equipment from the inventory
- View all equipment and availability status
- Check out equipment to a student
- Return checked-out equipment
- Track transactions with auto-generated transaction IDs
- Display role-specific user information
- Separate roles for Admin, Student Assistant, and Student

## Tech Stack

- Java
- JavaFX
- Object-Oriented Programming
- Java Collections Framework

## Project Structure

```text
.
├── App.java                # JavaFX GUI application
├── Main.java               # Console demo entry point
├── User.java               # Abstract base class for users
├── Admin.java              # Admin role and inventory management actions
├── StudentAssistant.java   # Checkout, return, and transaction actions
├── Student.java            # Student user role
├── Equipment.java          # Equipment model and availability logic
├── Inventory.java          # Inventory storage and lookup logic
├── Transaction.java        # Rental transaction model
└── Displaying.java         # Interface for displayable objects
Core Classes
User
An abstract base class that stores shared user information such as ID, name, and email.

Admin
Can add equipment, remove equipment, update equipment status, and view inventory details.

StudentAssistant
Can check out equipment, process returns, and create rental transactions.

Student
Represents a student user who can view their profile and inventory information.

Equipment
Represents rentable equipment with an asset ID, item type, status, availability state, and borrower information.

Inventory
Stores equipment in an ArrayList and supports adding, removing, searching, and displaying inventory items.

Transaction
Tracks checkout and return activity using a transaction ID, equipment item, user, action, and date.

How to Run
Run the Console Demo
Clone the repository:

git clone https://github.com/Rya19/SoftwareEngineeringProj---Student-Rental-Service.git
cd SoftwareEngineeringProj---Student-Rental-Service
Compile and run the console version:

javac Main.java
java Main
Run the JavaFX GUI
The GUI version uses JavaFX, which may need to be installed separately depending on your Java setup.

Compile:

javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls App.java
Run:

java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls App
Replace /path/to/javafx-sdk/lib with the location of your JavaFX SDK lib folder.

Example Workflow
An admin adds equipment to the inventory.
A student assistant checks out an item for a student.
The equipment status changes to Checked Out.
A transaction is created with the item, student, and date.
The item can later be returned and marked as Available.
Object-Oriented Concepts Used
Inheritance: Admin, StudentAssistant, and Student extend the User class.
Abstraction: User defines shared behavior for all user types.
Encapsulation: Class fields are private and accessed through getters and setters.
Polymorphism: Multiple classes implement their own version of displayInfo().
Interfaces: Displaying defines a shared display method for different objects.
Collections: Inventory uses an ArrayList to manage equipment.
Future Improvements
Add persistent file or database storage
Add login authentication
Improve transaction history display
Include the transaction action in transaction output
Add due dates and late return tracking
Add unit tests for inventory and checkout logic
Improve the JavaFX interface layout and styling

Built as a software engineering project focused on Java, object-oriented design, and rental inventory management.
