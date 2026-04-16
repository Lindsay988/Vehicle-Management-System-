# Vehicle Management System (Java OOP Project)

## 🚗 Overview
This is a Java-based Vehicle Management System that demonstrates Object-Oriented Programming (OOP) principles such as inheritance, interfaces, abstraction, and polymorphism.

The system simulates a rental environment where users can rent different types of vehicles, and pricing or discounts can be applied depending on customer type.

---

## 🧱 Project Structure
src/
│
├── Interfaces
│ ├── Discountable
│ └── Insurable
│
├── Rental
│ └── VMSMain
│
├── Services
│ └── RentalService
│
├── Users
│ ├── Customers
│ └── PremiumCustomers
│
└── Vehicle
├── Vehicle
├── Car
├── Motorcycle
└── Truck

---

## 🚀 Features

- Vehicle rental management system
- Multiple vehicle types (Car, Motorcycle, Truck)
- Customer management system
- Premium customer discounts
- Insurance-related functionality using interfaces
- Central rental service handling business logic
- Console-based execution via `VMSMain`

---

## 🧠 OOP Concepts Used

### 🔹 Inheritance
- `Car`, `Motorcycle`, and `Truck` extend the base `Vehicle` class

### 🔹 Interfaces
- `Discountable` → applies discounts for eligible customers
- `Insurable` → defines insurance-related behaviour

### 🔹 Polymorphism
- Vehicles and customers are handled dynamically through parent types

### 🔹 Encapsulation
- Fields in classes are kept private and accessed via getters/setters

---

## ⚙️ How to Run

1. Open the project in IntelliJ IDEA
2. Navigate to:Rental/VMSMain.java
3. Run the `main()` method

---

## 📌 Main Entry Point

```java
public class VMSMain {
 public static void main(String[] args) {
     // Program execution starts here
 }
}