# Assignment 2: Object-Oriented Programming — Inheritance and Abstraction

## A. Project Overview
The **Vehicle Management System** is a Java console application built to demonstrate core Object-Oriented Programming (OOP) principles: **abstraction**, **inheritance**, **polymorphism**, **composition**, and **aggregation**.

- **Abstraction:** Implemented via the `abstract class Vehicle`, which defines common properties (`brand`, `year`) and declares abstract behaviors (`startEngine()`, `stopEngine()`) while providing a concrete `displayInfo()` method.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, inheriting shared attributes and constructor logic via `super(brand, year)` while adding specialized fields.
- **Composition & Aggregation:** Each `Vehicle` instance holds a `Driver` object (composition), while a single `Driver` instance can be assigned to multiple vehicles (aggregation).

---

## B. Class Hierarchy

### Superclass & Subclasses
- **`Vehicle` (Abstract Superclass):** Stores `brand`, `year`, and a reference to `Driver`. Defines abstract methods `startEngine()` and `stopEngine()`, plus concrete methods `displayInfo()` and `displayAssignedDriver()`.
- **`Car` (Subclass of `Vehicle`):** Adds `doors` (`int`) and `fuelType` (`String`).
- **`Motorcycle` (Subclass of `Vehicle`):** Adds `hasSidecar` (`boolean`).
- **`Truck` (Subclass of `Vehicle`):** Adds `capacity` (`double`) and `numAxles` (`int`).
- **`Driver` (Associated Class):** Independent class containing `name` (`String`), `licenseNumber` (`String`), and `displayDriverInfo()`.

### Overridden Methods
- `startEngine()` and `stopEngine()` are overridden in `Car`, `Motorcycle`, and `Truck` to print vehicle-specific engine startup and shutdown messages.
- `displayInfo()` is overridden in all three subclasses to first call `super.displayInfo()` and then print subclass-specific attributes.

### Access Modifiers Used
- **`protected`:** Used for `brand` and `year` in `Vehicle` so subclasses can directly access inherited fields without breaking encapsulation from outside packages.
- **`private`:** Used for subclass-specific fields (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`), `Driver` fields (`name`, `licenseNumber`), and the `driver` reference inside `Vehicle` to ensure safe encapsulation via getters/setters.
- **`public`:** Used for constructors, overridden methods, and utility methods so `Main` can interact with all objects cleanly.

---

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src` directory:
   ```bash
   cd src
   ```
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the main program:
   ```bash
   java Main
   ```

---

## D. Screenshots

### Program Output
![Program Output](docs/screenshots/output.png)

*(Optional: If you add a UML diagram, uncomment the line below)*
<!-- ![UML Diagram](docs/uml-diagram.png) -->

---

## E. Reflection Section

Using inheritance significantly simplified the system design by eliminating duplicate code across different vehicle types. Instead of repeating `brand`, `year`, and driver assignment logic in `Car`, `Motorcycle`, and `Truck`, all common structure was centralized in the abstract `Vehicle` class and initialized cleanly through constructor chaining (`super(brand, year)`). Furthermore, storing all subclass instances inside a single `Vehicle[]` array allowed `Main` to process diverse vehicles uniformly through polymorphism.

Method overriding enabled each subclass to customize shared behaviors without changing the method signatures used in `Main`. Calling `startEngine()` or `displayInfo()` on a `Vehicle` reference automatically executes the specialized logic for a car, motorcycle, or truck at runtime. One key challenge when working with `protected` and package-private (default) access modifiers was balancing convenience and strict encapsulation: while `protected` made accessing `brand` and `year` straightforward inside subclasses, keeping subclass-specific fields `private` and checking for `null` driver references ensured the program remained safe against unintended data modification and `NullPointerException` errors.
