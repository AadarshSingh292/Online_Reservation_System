# Online Reservation System

A Java-based Online Reservation System developed using Core Java and Swing GUI. The project simulates a real-world reservation platform where users can book tickets, calculate fares, manage bookings, and view booking history. It demonstrates Object-Oriented Programming (OOP) concepts, file handling, exception handling, and GUI development in Java.

---

## Project Overview

The Online Reservation System allows users to:

* Book Bus, Train, and Flight tickets
* Enter passenger information
* Select seat preferences
* Calculate fares automatically
* Save booking records
* View booking history
* Store reservation data in CSV files

This project was built to strengthen Core Java concepts and demonstrate practical implementation of OOP principles.

---

## Features

### Passenger Management

* Enter passenger details
* Validate booking information
* Store customer records

### Reservation Management

* Bus Reservation
* Train Reservation
* Flight Reservation
* Dynamic fare calculation

### Booking History

* View previously booked reservations
* Load records from CSV file
* Maintain reservation history

### Data Persistence

* Save reservations in CSV format
* Load booking history automatically

### User Interface

* Interactive Swing-based booking form
* User-friendly input fields
* Reservation confirmation dialogs

---

## Technologies Used

| Technology            | Purpose                       |
| --------------------- | ----------------------------- |
| Java                  | Core Programming Language     |
| Java Swing            | Graphical User Interface      |
| Collections Framework | Data Storage                  |
| File Handling         | CSV Data Storage              |
| OOP Concepts          | Application Design            |
| Exception Handling    | Validation & Error Management |

---

## OOP Concepts Implemented

### Encapsulation

Private fields are protected using getters and setters.

Example:

```java
private String customerName;

public String getCustomerName() {
    return customerName;
}

public void setCustomerName(String customerName) {
    this.customerName = customerName;
}
```

### Inheritance

Customer inherits properties from Person.

```java
Person
   ↓
Customer
```

### Abstraction

Reservation is implemented as an abstract class.

```java
public abstract class Reservation {
    public abstract double calculateFare();
}
```

### Polymorphism

Different reservation types calculate fares differently.

```java
BusReservation
TrainReservation
FlightReservation
```

Each overrides:

```java
calculateFare()
```

### Interface

Repository operations are defined through an interface.

```java
ReservationRepository
```

Implemented by:

```java
FileReservationRepository
```

---

## Project Structure

```text
OnlineReservationSystem
│
├── src
│   └── com
│       └── reservation
│           ├── Main.java
│           ├── gui
│           │   └── BookingFrame.java
│           ├── model
│           │   ├── Person.java
│           │   ├── Customer.java
│           │   ├── Reservation.java
│           │   ├── BusReservation.java
│           │   ├── TrainReservation.java
│           │   └── FlightReservation.java
│           ├── service
│           │   └── ReservationService.java
│           ├── repository
│           │   ├── ReservationRepository.java
│           │   └── FileReservationRepository.java
│           └── exception
│               └── InvalidBookingException.java
│
├── data
│   └── reservations.csv
│
└── README.md
```

---

## Reservation Workflow

```text
User Opens Application
          ↓
Enter Passenger Details
          ↓
Select Reservation Type
          ↓
Fare Calculation
          ↓
Booking Validation
          ↓
Save Reservation
          ↓
Store in CSV File
          ↓
Display Confirmation
```

---

## Sample Reservation

| Field            | Value                                     |
| ---------------- | ----------------------------------------- |
| Name             | Aadarsh Singh                             |
| Age              | 23                                        |
| Gender           | Male                                      |
| Phone            | 9321858495                                |
| Email            | [aadi@gmail.com](mailto:rahul@gmail.com)  |
| From             | Delhi                                     |
| To               | Mumbai                                    |
| Travel Date      | 2026-07-10                                |
| Reservation Type | Train                                     |
| Seat Preference  | Lower                                     |

---

## Exception Handling

The application handles:

* Empty input fields
* Invalid age values
* Invalid phone numbers
* Incorrect booking details
* File read/write errors

Custom Exception:

```java
InvalidBookingException
```

---

## How to Run

### Linux / macOS

```bash
cd OnlineReservationSystem
javac -d out src/com/reservation/**/*.java src/com/reservation/*.java
java -cp out com.reservation.Main
```

### Windows PowerShell

```powershell
cd OnlineReservationSystem

$files = Get-ChildItem -Recurse src -Filter *.java |
ForEach-Object { $_.FullName }

javac -d out $files

java -cp out com.reservation.Main
```

---

## Screenshots

Add screenshots of:

* Booking Form
* Successful Reservation
* Booking History Window

Example:

```markdown
![Booking Form](screenshots/booking-form.png)
![Booking History](screenshots/booking-history.png)
```

---

## Future Enhancements

* Database Integration (MySQL)
* Login and Registration System
* Online Payment Gateway
* Admin Dashboard
* Ticket Cancellation
* PDF Ticket Generation
* Email Confirmation Service
* Spring Boot REST API Version

---

## Learning Outcomes

Through this project, I gained practical experience in:

* Object-Oriented Programming
* Java Swing GUI Development
* Collections Framework
* File Handling
* Exception Handling
* Software Design Principles
* Layered Application Architecture

---

## Author

**Aadarsh Singh**

