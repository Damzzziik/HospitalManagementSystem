
# Hospital Management System

**Student:** Damir Budanov  
**Group:** SE-2610  
**Course:** Object-Oriented Programming  
**Assignment:** 2

## Project Description

Hospital Management System is a Java console application
for managing patients, doctors, departments and appointments.

## Main Features

- Display all patients and doctors.
- Display departments and appointments.
- Find a person by ID.
- Add patient charges.
- Pay patient bills.
- Update doctor specialization.
- Validate input data.
- Generate unique IDs automatically.

## Project Structure

- Main.java - Main program and console menu.
- Person.java - Parent class for patients and doctors.
- Patient.java - Patient information and billing operations.
- Doctor.java - Doctor information and specialization.
- Department.java - Department and its doctors.
- Appointment.java - Patient and doctor appointment.
- AppointmentDetails.java - Date, time and room.
- Billable.java - Interface for billing operations.
- TestHospital.java - Tests for the system.

## OOP Principles

### Encapsulation

Private fields are accessed through getters and setters.
Validation protects objects from invalid values.

### Inheritance

Patient and Doctor extend the Person class.

### Polymorphism

A Person array stores Patient and Doctor objects.
The displayInfo() method works differently for each class.

### Abstraction

The Billable interface defines billing operations
without providing their implementation.

## Class Relationships

- Inheritance: Patient and Doctor extend Person.
- Realization: Patient implements Billable.
- Association: Appointment uses Patient and Doctor.
- Aggregation: Department contains existing Doctor objects.
- Composition: Appointment creates its own AppointmentDetails.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Run the main method.
4. Select an operation from the console menu.
5. Enter 0 to exit.

## Testing Results

| Test | Input | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| 1. Add charge | 2000 | true, 7000.0 | true, 7000.0 | PASS |
| 2. Pay bill | 3000 | true, 4000.0 | true, 4000.0 | PASS |
| 3. Overpayment | 5000 | false, 4000.0 | false, 4000.0 | PASS |
| 4. Negative amount | -1000 | false, 4000.0 | false, 4000.0 | PASS |
| 5. Zero amount | 0 | false, 4000.0 | false, 4000.0 | PASS |
| 6. NaN | Double.NaN | false, 4000.0 | false, 4000.0 | PASS |
| 7. Infinity | Double.POSITIVE_INFINITY | false, 4000.0 | false, 4000.0 | PASS |
| 8. Invalid name | Empty string | Test Patient | Test Patient | PASS |
| 9. Invalid age | -5 | 20 | 20 | PASS |
| 10. Invalid salary | -1000 | 500000.0 | 500000.0 | PASS |
| 11. Unique IDs | Patient and Doctor | Different IDs | 1 and 2 | PASS |
| 12. Invalid patient constructor | Invalid values | Default values | Unknown, 0, Not assigned, 0.0 | PASS |
| 13. Department | Neurology department | Doctor information | Test Doctor displayed | PASS |
| 14. Appointment | Patient, doctor, date, time, room | Appointment information | Correct information displayed | PASS |
| 15. Update specialization | Cardiology | Updated appointment | Cardiology displayed | PASS |
| 16. Invalid doctor constructor | Invalid values | Default values | Unknown, 0, Not assigned, 0.0 | PASS |

### Test Summary

- Total executed tests: 16
- Passed: 16
- Failed: 0
- Success rate: 100%

Separate console menu tests were not recorded.

## Conclusion

The project demonstrates object-oriented programming
principles, class relationships, input validation,
interfaces and polymorphism in Java.
All 16 executed tests passed successfully.


## UML Class Diagram

![UML Class Diagram](docs/UML.png)
