# Horizon Bus Ticket Reservation System

A console-based Bus Ticket Reservation System built in Java that allows users to view available routes, book bus tickets, and cancel reservations based on real-time seat availability.

This project was developed as a practical assignment to demonstrate core **Object-Oriented Programming (OOP)** concepts in Java by structuring clean, modular, and maintainable code.

---

## Features

* **View Available Routes & Buses:** Displays real-time schedules, pricing (RWF), and seat availability counters.
* **Book a Ticket:** Captures passenger information, updates bus seating capacity dynamically, and prints a formatted transaction ticket.
* **Cancel a Ticket:** Restores available seats back to the specific bus using a unique Ticket ID lookup system.
* **Input Validation:** Prevents application crashes from invalid data entries (e.g., entering letters instead of menu numbers).

---

## OOP Concepts Demonstrated

* **Encapsulation:** All data properties within entities (like `Bus`, `Route`, `Customer`) are marked `private` or `final` and accessed securely via public getters and state management methods.
* **Object Composition:** Classes are linked logically rather than structurally. For instance, a `Bus` object references a `Route` object, and a `Booking` object encapsulates both a `Customer` and a `Bus`.
* **Single Responsibility Principle (SRP):** Each class handles exactly one job. Seating transactions belong to the `Bus`, receipts belong to the `Booking`, and the execution control loop is restricted to the main system runner.

---

## Project Structure

The project files follow standard Java package routing matching the physical folder structure:

```text
HorizonReservationSystem/
└── src/
    └── horizon/
        ├── Route.java               # Route model (Source, Destination, Price)
        ├── Bus.java                 # Bus model & Seat management counters
        ├── Customer.java            # Passenger information entity
        ├── Booking.java             # Ticket transaction & ID generator
        └── ReservationSystem.java   # Core system controller & Main class
```

---

## How to Run the Project

### Prerequisites

Make sure you have the Java Development Kit (JDK) installed on your system.

### Running from the Terminal

1. Open your terminal or command prompt and navigate to the root directory containing the `src` folder:

```bash
cd HorizonReservationSystem/src
```

2. Compile all the Java class files within the package folder:

```bash
javac horizon/*.java
```

3. Run the main application entry point:

```bash
java horizon.ReservationSystem
```

---

> **Tip:** If you make changes to the code during testing, you can compile and run it instantly using a single chained command:
>
> ```bash
> javac horizon/*.java && java horizon.ReservationSystem
> ```
