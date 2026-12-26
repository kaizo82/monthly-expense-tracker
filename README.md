# Expense Tracker Dashboard

A desktop-based Expense Tracker application built using **Java, JavaFX, and Maven** that helps users record expenses, visualize spending patterns, and gain insights into their financial habits.

---

## Features

* Add expenses with:

  * Expense Name
  * Amount
  * Category (Dropdown)
* Interactive JavaFX dashboard
* Expense history displayed using **TableView**
* Category-wise spending visualization using **PieChart**
* Dynamic percentage insight for each expense
* CSV-based persistent storage (data is retained after restarting the application)
* Popup alerts for successful operations and invalid input
* Clean and modular architecture (UI, Service, Model, Utils)

---

## Technologies Used

* Java 21
* JavaFX
* Apache Maven
* File Handling (CSV)
* Java Collections Framework

---

## Project Structure

```
src/
 ├── model/
 │     └── Expense.java
 ├── service/
 │     └── ExpenseService.java
 ├── utils/
 │     └── FileHandler.java
 ├── ui/
 │     └── AppUI.java
 └── Main.java
```

---

## How It Works

1. User enters expense details.
2. Expense is sent to the service layer.
3. Service creates an `Expense` object.
4. Expense is stored in memory and saved to a CSV file.
5. TableView updates instantly.
6. PieChart refreshes to display category-wise distribution.
7. Insight percentage is recalculated based on total expenses.

---

## Screenshots

> Add screenshots of your application here.

Example:

```
screenshots/dashboard.png
```

---

## Future Improvements

* Edit existing expenses
* Delete expenses from the UI
* Search and filter expenses
* Monthly reports
* MySQL database integration
* Spring Boot REST API backend
* User authentication

---

## Learning Outcomes

Through this project I learned:

* Object-Oriented Programming (OOP)
* JavaFX GUI development
* Event handling
* Java Collections
* File handling using CSV
* Maven dependency management
* Data visualization using PieChart and TableView
* Modular software design

---
## API Demo

## API Demo

### 1. Retrieve users
![Retrieve users](<Screenshot 2026-12-26 203529.png>)

### 2. Create a sample user
![Create user](<Screenshot 2026-12-26 203942.png>)

### 3. Bug with assigned user
![Bug assignment](<Screenshot 2026-12-26 204235.png>)

## Author

**Kovid Gaur**

Computer Science Engineering Student

Java | DSA | JavaFX | Spring Boot (Learning) | React | Node.js
