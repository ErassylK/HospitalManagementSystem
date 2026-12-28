# Hospital Management System

## Overview

Hospital Management System is a Java console application developed for Object-Oriented Programming Assignment 2 at Astana IT University. It manages patients, doctors, hospital departments, appointments and patient bills using arrays and existing object references.

The application demonstrates encapsulation, inheritance, polymorphism, abstraction and object relationships. All data is stored in memory and is reset when the application is restarted.

## Requirements

- Java 26 (JDK 26)
- IntelliJ IDEA (recommended)

## How to Run

### IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Select JDK 26 in Project Structure.
3. Open src/Main.java.
4. Run the main() method.

### Terminal

From the project root in PowerShell, run:

```powershell
javac -d out (Get-ChildItem src -Filter *.java).FullName
java -cp out Main
```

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
└── README.md
```

## Application Menu

| Option | Action |
| --- | --- |
| 1 | Display all patients |
| 2 | Display all doctors |
| 3 | Display departments and their doctors |
| 4 | Display appointments and their details |
| 5 | Find a person by ID |
| 6 | Add a patient charge |
| 7 | Pay a patient bill |
| 8 | Update a doctor's specialization |
| 0 | Exit |

## OOP Concepts

- **Encapsulation:** Fields are private or protected. Public methods provide controlled access. Patient balances can only be changed through billing operations after construction.
- **Inheritance:** Patient and Doctor extend Person. Person is their direct superclass, and Object is their indirect superclass.
- **Polymorphism:** Patient and Doctor override displayInfo() and toString(). Main calls displayInfo() through a common Person array.
- **Abstraction:** The Billable interface defines addCharge() and payBill(), which Patient implements.
- **Aggregation:** Department stores references to existing Doctor objects in an array.
- **Association:** Appointment references an existing Patient and Doctor. Changes to a doctor are visible through the appointment.
- **Composition:** Appointment creates and owns its AppointmentDetails object through a private final reference.
- **Access modifiers:** Patient uses the protected id and the inherited public getName() method. Its package-private getPatientSummary() helper is called from Main.

## Validation

Names, diagnoses, specializations and appointment details reject null or blank strings. Age must be between 0 and 120. Salaries and initial balances must be finite and nonnegative. Billing operations reject zero, negative or nonfinite amounts. Payments cannot exceed the outstanding balance, and charges cannot produce an infinite balance.

Invalid constructor arguments use safe defaults. Invalid updates preserve the existing state.

## Testing

The source code was compiled with JDK 26 and tested using a temporary Java test harness and console input. The table records observed results from the tests.

| Test scenario | Input | Expected result | Actual result | Status |
| --- | --- | --- | --- | --- |
| Unique IDs | Create Patient and Doctor | IDs are different | IDs are different | Pass |
| Invalid constructor and setter values | Blank name, age 121, negative salary; invalid setter values | Safe defaults or unchanged existing values | Defaults: Unknown, 0, 0.0; existing valid values preserved | Pass |
| Add charge | Starting balance 5000; charge 2000 | Balance 7000 | Balance 7000.0 | Pass |
| Pay bill | Starting balance 7000; pay 3000 | Balance 4000 | Balance 4000.0 | Pass |
| Reject excessive payment | Starting balance 4000; pay 5000 | Rejected; balance remains 4000 | Rejected; balance remains 4000.0 | Pass |
| Reject invalid amounts | 0, -1, NaN, positive and negative infinity; charge overflow | Rejected; balance unchanged | All rejected; balance unchanged | Pass |
| Update doctor specialization | Change Daniel's specialization to Internal Medicine, then Surgery | Appointment shows updated specialization | Appointment shows both updated values when displayed | Pass |
| Display department and appointment | Menu options 3 and 4 | Correct linked doctors and appointment details | Departments, doctors, dates, times and rooms displayed | Pass |
| Unknown ID and invalid menu input | Option 5 with ID 999; input abc | Error messages; menu continues | Person not found; Invalid input; menu continues | Pass |
| Exit | Option 0 | Program exits normally | Goodbye!; exit code 0 | Pass |

## UML Class Diagram

The UML diagram should be placed in the docs folder and reflect the final implementation, including inheritance, interface realization, aggregation, association and composition.

