# Java Swing GUI & OOP Mini Projects

A collection of Java mini-projects developed in **NetBeans**, combining desktop **GUI applications** built with **Java Swing & AWT** alongside core **Object-Oriented Programming (OOP)** concepts, exception handling, and basic unit testing.

## Projects Included

### 1. Calculator (`projects/calculator`)
A desktop GUI calculator built with **Java Swing** and **AWT** (`calculator.Calculator`).
- **UI & Layout:** Uses `JFrame`, `JLabel`, `JTextField` (with a non-editable result field), `JButton`, and a `6x2` `GridLayout` (500×400, non-resizable).
- **Event Handling:** Implements `ActionListener` to handle button clicks (`+`, `-`, `*`, `/`, `%`, `clear`).
- **Validation & Error Handling:** Handles empty inputs, invalid non-integer inputs via `NumberFormatException`, and prevents division/modulo by zero with user-friendly messages.
- **Note:** Currently performs integer arithmetic (`Integer.parseInt`).

### 2. Temperature Converter (`projects/tempConverter`)
A desktop GUI utility to convert temperatures from **Fahrenheit (°F) to Celsius (°C)** (`tempconverter.TempConverter`).
- **UI & Layout:** Built using `JFrame`, `JLabel`, `JTextField` (read-only output field), `JButton`, and a `3x2` `GridLayout` with 5px gaps (400×150, non-resizable).
- **Event Handling:** Implements `ActionListener` for `Convert` and `Clear` actions.
- **Calculation & Validation:** Parses floating-point input (`Double.parseDouble`), applies the formula `(F - 32) * 5 / 9`, formats output to 2 decimal places (`String.format("%.2f", c)`), and handles empty or non-numeric inputs gracefully.

### 3. Management System (`projects/management system`)
An **Object-Oriented Programming (OOP)** project structured across multiple packages:
- **`base` (`Person.java`):** Base class demonstrating encapsulation (`protected` fields `name` and `id`, getters/setters), constructor overloading, `static` initialization block (`"System Intialized..."`), a `static` instance counter (`count`), and a `display_info()` method.
- **`package1`:** Contains the `Student` class.
- **`package2`:** Contains the `university` class (with nested `Details`).
- **`management`:** Contains the main execution and test classes (`ManagementSystem`, `test`, `test2`, `testclass`).
- **`test/package1`:** Includes `StudentTest.java` for basic unit testing.

## Tech Stack & Libraries
- **Language:** Java
- **GUI & Event Handling:** `javax.swing` (`JFrame`, `JButton`, `JLabel`, `JTextField`), `java.awt` (`GridLayout`), `java.awt.event` (`ActionListener`, `ActionEvent`)
- **Concepts Covered:** OOP (Encapsulation, Static Members, Constructor Overloading, Packages), Event-Driven Programming, Exception Handling (`NumberFormatException`)
- **IDE:** NetBeans (Ant-based projects)

