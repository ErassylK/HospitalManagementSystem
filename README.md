# Hospital Management System

A console-based Java application for managing hospital data, including patients, doctors, departments, and appointments. The project was developed as an object-oriented programming assignment at Astana IT University.

## Features

- View lists of patients, doctors, departments, and appointments.
- Find a patient or doctor by unique ID.
- Add charges for services to a patient's account.
- Pay a patient's bill with validation of the entered amount.
- Change a doctor's specialization.
- Demonstrate inheritance, polymorphism, encapsulation, and relationships between objects.
- Validate user input and numeric values.

## Technologies

- Java 17+
- IntelliJ IDEA
- Console interface

## Requirements

- JDK 17 or newer installed.
- The `JAVA_HOME` environment variable must point to the installed JDK.
- A terminal or IDE with Java support.

Check the Java installation:

```bash
java -version
javac -version
```

## Running the Application

### IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Make sure the installed JDK is selected in the project settings.
3. Open `src/Main.java`.
4. Run the `main` method.

### Command Line

Run the following commands from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

## Application Menu

| Key | Action |
| --- | --- |
| `1` | Show all patients |
| `2` | Show all doctors |
| `3` | Show departments |
| `4` | Show appointments |
| `5` | Find a person by ID |
| `6` | Charge a patient for a service |
| `7` | Pay a patient's bill |
| `8` | Change a doctor's specialization |
| `0` | Exit |

## Project Structure

```text
HospitalManagementSystem/
├── src/
│   ├── Main.java
│   ├── Person.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Department.java
│   ├── Appointment.java
│   ├── AppointmentDetails.java
│   └── Billable.java
├── HospitalManagementSystem_UML.png
├── HospitalManagementSystem.iml
├── .gitignore
└── README.md
```

## Implemented OOP Principles

| Principle | Implementation in the project |
| --- | --- |
| Encapsulation | Private fields and setters that validate values |
| Inheritance | The `Patient` and `Doctor` classes inherit from `Person` |
| Polymorphism | Overridden `displayInfo()` and `toString()` methods in subclasses |
| Abstraction | The `Billable` interface for managing patient accounts |
| Association | An appointment connects a patient object with a doctor object |
| Aggregation | A department contains a list of existing doctors |
| Composition | `Appointment` creates and stores an `AppointmentDetails` object |
| Access modifiers | Uses public, private, protected, and package-private elements |

## Validation

- Name, diagnosis, and specialization cannot be empty.
- Age must be between 0 and 120 years.
- Salary and initial balance cannot be negative.
- Charge and payment amounts must be finite positive numbers.
- Payments cannot exceed the outstanding bill balance.
- Previous values are preserved after an invalid operation.
- Invalid text input does not interrupt the menu.

## UML Diagram

![UML diagram of the hospital management system](HospitalManagementSystem_UML.png)
