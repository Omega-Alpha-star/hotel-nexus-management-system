# 🏨 Hotel Nexus System

![Java](https://img.shields.io/badge/Java-23-blue)
![Maven](https://img.shields.io/badge/Maven-Build-orange)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Architecture](https://img.shields.io/badge/Architecture-DAO%20%7C%20Service%20Layer-green)
![Status](https://img.shields.io/badge/Project-Completed-brightgreen)

A Java backend system simulating a hotel management platform similar to systems used in real hotels for managing guests, reservations, rooms, and payments.

# Features
Staff Management
- Staff login
- Staff account creation
- Role-based staff (ADMIN / RECEPTIONIST)

Guest System
- Guest registration
- Guest profile storage
- View registered guests

Reservation System
- Create reservations
- Prevent double booking
- View reservations
- Cancel reservations

Room Management
- View available rooms
- Room status tracking
- Automatic room availability search

Check-In / Check-Out
- Guest check-in
- Guest check-out
- Automatic room status updates

Payment System
- Automatic stay cost calculation
- Payment record creation
- Payment history linked to reservations

Security
- BCrypt password hashing
- PreparedStatement protection against SQL injection
- Role-based staff authentication

# System Architecture
The project follows a layered backend architecture:
```
Console UI (Main)
        ↓
Service Layer
        ↓
DAO Layer
        ↓
MySQL Database
```
# Reservation Lifecycle
```
RESERVED → CHECKED_IN → CHECKED_OUT
                 ↓
              CANCELLED
```

# Packages
```
hotel.nexus.main       → Application entry point
hotel.nexus.service    → Business logic
hotel.nexus.dao        → Database operations
hotel.nexus.model      → Entity classes
hotel.nexus.util       → Utility classes
hotel.nexus.exceptions → Custom exceptions
```

# Project Structure
```
hotel-nexus
│
├── src
│   └── hotel
│       └── nexus
│           ├── main
│           │     └── Main.java
│           │
│           ├── model
│           │     ├── Guest.java
│           │     ├── Room.java
│           │     ├── RoomType.java
│           │     ├── Reservation.java
│           │     ├── Payment.java
│           │     └── User.java
│           │
│           ├── dao
│           │     ├── GuestDAO.java
│           │     ├── RoomDAO.java
│           │     ├── ReservationDAO.java
│           │     ├── PaymentDAO.java
│           │     ├── RoomTypeDAO.java
│           │     └── UserDAO.java
│           │
│           ├── service
│           │     ├── GuestService.java
│           │     ├── RoomService.java
│           │     ├── ReservationService.java
│           │     ├── PaymentService.java
│           │     └── UserService.java
│           │
│           ├── util
│           │     ├── DBConnection.java
│           │     └── PasswordUtil.java
│           │
│           └── exceptions
│                 └── ReservationNotFoundException.java
│
├── pom.xml
├── README.md
└── .gitignore
```
# 🛠 Technologies Used
- Java
- JDBC
- MySQL
- Maven
- BCrypt (password hashing)
- IntelliJ IDEA

# 🗄 Database Schema
- users
- guests
- room_types
- rooms
- reservations
- payments

# ⚙ Example Workflow
```
=== HOTEL NEXUS ===

1 Staff Login
2 Create Staff
3 Exit

After login:

=== STAFF MENU ===

1 Register Guest
2 View Available Rooms
3 Create Reservation
4 Check In Guest
5 Check Out Guest
6 View Reservations
7 Cancel Reservation
8 View Guests
9 Logout
```

# 🚀 How to Run
```
1. Clone the repository:
  - git clone https://github.com/Omega-Alpha-star/hotel-nexus-management-system.git
2. Open the project
  - Open the project in IntelliJ IDEA
3. Create and configure MySQL database
  - Create the database: "CREATE DATABASE hotel_nexus;"
  - Create and run the table creation scripts provided in the project -> "Database Schema".
4. Configure database connection
  - Update database credentials in: "DBConnection.java"
6. Run the application
  - Main.java
```

# 📚 Concepts Demonstrated
- DAO Pattern
- Service Layer Architecture
- JDBC Database Integration
- PreparedStatement Security
- Password Hashing (BCrypt)
- Business Logic Separation
- Reservation Conflict Prevention

# 📈 Future Improvements
- Web interface (Spring Boot + REST API)
- Reporting dashboard
- Room maintenance management
- Guest reservation history
- Revenue analytics

# 👨‍💻 Author
```
Alpha Badibanga  
Information Technology – Backend Development  
Tshwane University of Technology
```











