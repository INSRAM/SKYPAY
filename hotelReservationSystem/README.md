# 🏨 Hotel Reservation System

This project is a console-based **Hotel Reservation System** implemented in Java.
It demonstrates core backend concepts such as entity management, booking validation,
exception handling, and immutable snapshot-based reservations.

The system allows managing **rooms**, **users**, and **bookings**, while enforcing
business rules like room availability and sufficient user balance.

---

## 🌟 Features

- **Room Management**
  - Create new rooms
  - Update room type and price

- **User Management**
  - Create new users
  - Update user balance

- **Room Booking**
  - Book rooms for a given date range
  - Enforces:
    - Sufficient **user balance**
    - **Room availability** (no overlapping bookings)

- **Immutable Bookings (Snapshot Design)**
  - Each booking stores a **snapshot** of the room and user at booking time
  - Future changes to room price/type or user balance do **not** affect past bookings

- **Data Reporting**
  - Prints all rooms, users, and bookings
  - Output is ordered from **latest created to oldest**

- **Error Handling**
  - Custom `HotelServiceException` for:
    - Insufficient balance
    - Room not available
    - Invalid dates
    - User or room not found

---

## ⚙️ Technologies

- **Language:** Java
- **Execution Model:** Console-based
- **Environment:** VS Code Java Project (no external frameworks)

---

## 📂 Project Structure

```

hotelReservationSystem/
└── src/
└── main/
└── java/
├── Main.java
├── service/
│   └── Service.java
├── entity/
│   ├── Room.java
│   ├── User.java
│   ├── Booking.java
│   └── RoomType.java
└── exception/
└── HotelServiceException.java
└── README.md

```

---

## ✨ Key Components

| Component | Type | Responsibility |
|--------|------|----------------|
| `Main.java` | Application Entry | Demonstrates the system by creating rooms and users, performing bookings, handling failures, and printing reports. |
| `Service.java` | Service Layer | Contains all core business logic: room creation, user management, booking validation, and reporting. |
| `Room.java` | Entity | Represents a hotel room with type and price per night. |
| `User.java` | Entity | Represents a user with an available balance. |
| `Booking.java` | Entity | Represents a reservation and stores **snapshots** of the room and user at booking time. |
| `RoomType.java` | Enum | Defines supported room categories (e.g., standard, junior, master suite). |
| `HotelServiceException.java` | Exception | Custom domain exception used to signal booking and validation errors. |

---

## 🏨 Booking Rules & Logic

- A booking is allowed only if:
  - The user has **sufficient balance**
  - The room is **free** for the requested date range
- Room availability is checked using the condition:
```

(newCheckIn < existingCheckOut) AND (newCheckOut > existingCheckIn)

````
- Booking duration is calculated using date-only logic (ignores time-of-day).

---

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or later recommended)
- Visual Studio Code with Java Extension Pack

---

### 🔧 Compile and Run (Without Maven)

From the `hotelReservationSystem` directory:

#### Compile all source files
```bash
javac -d out $(find src/main/java -name "*.java")
````

#### Run the application

```bash
java -cp out main.java.Main
```


## 📝 Design Notes

* The system uses **exception-driven validation**.
* Business rules are enforced in the service layer.
* The snapshot-based booking model ensures **historical accuracy**.
* No databases or external libraries are used, keeping the project simple and focused.

---

## 📌 Author

Developed as part of a technical assessment to demonstrate Java backend design,

* Clean domain modeling
* Business rule enforcement
* Exception handling
* Immutable snapshot design
