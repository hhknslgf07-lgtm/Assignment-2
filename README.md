# Vehicle Management System

**Course:** Object-Oriented Programming  
**Assignment:** Assignment 2 – Inheritance and Abstraction  
**Programming Language:** Java

---

## 1. Project Overview

The Vehicle Management System is a Java application developed to demonstrate the main principles of Object-Oriented Programming (OOP).

The system manages different types of vehicles, including cars, motorcycles, and trucks. It also stores driver information and allows drivers to be assigned to vehicles.

The main purpose of this project is to demonstrate inheritance, abstraction, encapsulation, polymorphism, composition, and aggregation.

---

## 2. Project Structure

The project is organized into the following folders and files:

```text
Assignment 2/
│
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
│
├── docs/
│   ├── screenshots/
│   └── uml-diagram.png
│
├── README.md
└── .gitignore
```

---

## 3. Class Hierarchy

The project contains one abstract superclass and three subclasses.

### 3.1 Vehicle (Abstract Superclass)

Vehicle is the main abstract class.

It contains:
- brand – vehicle brand.
- year – vehicle production year.
- driver – assigned driver.

The class has a constructor that initializes the brand and year fields.

It also defines two abstract methods:
- startEngine()
- stopEngine()

The concrete method displayInfo() displays basic vehicle information.

### 3.2 Car (Subclass)

Car extends the Vehicle class.

Additional fields:
- doors – number of doors.
- fuelType – type of fuel.

The class uses the super() keyword to call the superclass constructor.

It overrides the startEngine(), stopEngine(), and displayInfo() methods.

### 3.3 Motorcycle (Subclass)

Motorcycle extends the Vehicle class.

Additional field:
- hasSidecar – indicates whether the motorcycle has a sidecar.

It overrides the startEngine(), stopEngine(), and displayInfo() methods.

### 3.4 Truck (Subclass)

Truck extends the Vehicle class.

Additional fields:
- capacity – vehicle carrying capacity.
- numAxles – number of axles.

It overrides the startEngine(), stopEngine(), and displayInfo() methods.

### 3.5 Driver Class

Driver stores information about each driver.

Fields:
- name – driver's name.
- licenseNumber – driver's license number.

The displayDriverInfo() method displays the driver's information.

---

## 4. Object-Oriented Programming Principles

### 4.1 Inheritance

Inheritance is implemented using the extends keyword.

Car, Motorcycle, and Truck inherit common fields and methods from the Vehicle superclass.

This reduces code duplication and makes the program easier to maintain.

### 4.2 Abstraction

Vehicle is an abstract class that cannot be instantiated directly.

It defines abstract methods that must be implemented by its subclasses.

### 4.3 Encapsulation

The project uses private and protected access modifiers.

Private fields restrict direct access from other classes, while protected fields allow subclasses to access inherited data.

### 4.4 Method Overriding

Each subclass overrides the startEngine() and stopEngine() methods.

This allows different vehicle types to have their own engine behavior.

The displayInfo() method is also overridden to display additional information about each vehicle.

### 4.5 Constructor Chaining

The super() keyword is used in the constructors of Car, Motorcycle, and Truck.

It calls the Vehicle constructor and initializes the common vehicle fields.

### 4.6 Composition and Aggregation

The Vehicle class contains a reference to a Driver object.

The setDriver() method assigns a driver to a vehicle.

One Driver object can be associated with multiple Vehicle objects. This demonstrates aggregation.

The relationship between Vehicle and Driver is managed through object references.

---

## 5. Main Program and Polymorphism

The Main class creates objects of Car, Motorcycle, and Truck.

It also creates Driver objects and assigns them to vehicles.

All vehicle objects are stored in an array of the Vehicle type.

A for-each loop processes every vehicle and calls:
- startEngine()
- displayInfo()
- displayDriverInfo()
- stopEngine()

This demonstrates polymorphism because the same method calls produce different results depending on the actual vehicle object.

---

## 6. How to Compile and Run

### Requirements

- Java Development Kit (JDK).
- Visual Studio Code or another Java IDE.

### Compilation

Open the terminal in the project directory and execute:

```bash
javac src/*.java
```

### Running the Program

Execute:

```bash
java -cp src Main
```

The program will display vehicle information, engine operations, and driver information.

---

## 7. Screenshots

Screenshots of the program execution will be stored in the `docs/screenshots/` directory.

The screenshots will demonstrate:

1. Successful program execution.
2. Information about cars, motorcycles, and trucks.
3. Engine start and stop operations.
4. Driver information.
5. Processing different vehicle types using an array and a loop.

---

## 8. Testing

The project is tested to verify the correct behavior of all classes.

The following aspects are checked:

- Each subclass works independently.
- Overridden methods display the correct messages.
- Superclass constructors are called correctly.
- Drivers can be assigned to vehicles.
- The vehicle array stores different vehicle types.
- The loop processes all vehicles without errors.
- Null driver references are handled safely.

---

## 9. GitHub Workflow

The project is managed using Git and GitHub.

The repository follows a structured workflow with the following branches:

- main – working release.
- feature/vehicle – Vehicle superclass and subclasses.
- feature/driver – Driver class and vehicle-driver relationships.
- feature/main – main program and vehicle array.
- feature/docs – documentation and screenshots.

Meaningful commit messages are used to describe project changes.

---

## 10. Reflection

During this assignment, I learned how inheritance and abstraction help organize Java programs. By creating an abstract Vehicle class, I was able to place common fields and methods in one superclass and reuse them in Car, Motorcycle, and Truck. Method overriding allowed each subclass to implement its own engine behavior. Working with an array of Vehicle objects also helped me understand polymorphism.

One of the challenges was understanding access modifiers and object relationships. I learned the difference between private and protected fields and how the super keyword is used in constructor chaining. I also learned how to associate Driver objects with vehicles and how to handle null references safely. Overall, this assignment improved my understanding of object-oriented programming and Java class design.