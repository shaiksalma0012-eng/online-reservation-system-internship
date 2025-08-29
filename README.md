# 🚆 Online Reservation System (Oasis Infobyte Internship Task 1)

## 📌 Overview
This is a Java console-based **Online Reservation System** created for the Oasis Infobyte Java Development Internship.  
The program allows users to **log in**, **book tickets**, **view reservations**, and **cancel tickets** using a **MySQL database** for storage.

---

## 🛠 Features
- **User Authentication** – Login with username & password
- **Book Ticket** – Enter train details, class type, date of journey, and stations
- **View Reservations** – Display all booked tickets from the database
- **Cancel Ticket** – Delete an existing ticket using the passenger number
- **Logout** – End the session securely
- **MySQL Database Integration** using JDBC

---

## 🗄 Database Schema (MySQL)
```sql
CREATE DATABASE railway;
USE railway;

CREATE TABLE pnr_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50),
    portnumber INT,
    passengernumber VARCHAR(50),
    trainnumber VARCHAR(50),
    classtype VARCHAR(50),
    journeydate DATE,
    from_station VARCHAR(50),
    to_station VARCHAR(50)
);

