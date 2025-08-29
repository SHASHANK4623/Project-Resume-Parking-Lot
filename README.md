# 🚗 Parking Lot Management System (Java - Console Based)

## 📌 Overview
This project is a **console-based Parking Lot Management System** implemented in **Java**.  
It demonstrates **Low-Level Design (LLD)** principles with **Object-Oriented Programming (OOP)** and basic **DSA** usage.

The system manages **two-wheeler** and **four-wheeler** parking slots.  

### 🎯 Core Functionalities
- Park a vehicle  
- Unpark a vehicle  
- Display current parking lot status  

---

## ⚙️ Features
- ✅ **Abstraction & Inheritance** → `Vehicle`, `TwoWheeler`, `FourWheeler`  
- ✅ **Encapsulation** → Controlled access to fields  
- ✅ **Composition** → `ParkingLot` manages `ParkingSlot` objects  
- ✅ **DSA** → `ArrayList` used for dynamic slot management  
- ✅ **Error Handling** → Input validation for menu and vehicle type  
- ✅ **Console Menu System** → Interactive user experience  

---

## 🏗️ Class Design (LLD)

### 🔹 Vehicle (Abstract Class)
- Base class with `numberPlate` and `type`  
- Subclasses: `TwoWheeler`, `FourWheeler`  

### 🔹 ParkingSlot
- Represents a single parking slot  
- Holds vehicle info and slot occupancy status  

### 🔹 ParkingLot
- Manages slots for **both two-wheelers and four-wheelers**  
- Provides methods:  
  - `parkVehicle()`  
  - `unparkVehicle()`  
  - `displayStatus()`  

### 🔹 Main
- Console runner class  
- Provides **menu-driven UI** for user interaction  

---

## 📂 Project Structure
```
ParkingLot/
├── Main.java
├── Vehicle.java
├── TwoWheeler.java
├── FourWheeler.java
├── ParkingSlot.java
└── ParkingLot.java
