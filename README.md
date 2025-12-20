# ATM Simulation System

A Java-based ATM Simulation System that replicates real-world ATM operations using a graphical user interface (GUI). The project emphasizes robust error handling, proper data validation, modular design, and seamless integration between components.

This project is developed as part of an academic evaluation and follows standard software engineering practices.

---

## Project Overview

The ATM Simulation System allows users to securely log in and perform essential banking operations such as balance inquiry, cash withdrawal, cash deposit, and logout. The system ensures reliability through exception handling, input validation, and clean integration between modules.

---

## Core Feature Implementation

The following core ATM functionalities are fully implemented and integrated:

- User authentication using Account Number and PIN  
- Balance inquiry  
- Cash withdrawal with sufficient balance validation  
- Cash deposit  
- Secure logout  
- Real-time balance updates after each transaction  

---

## Error Handling & Robustness

- Invalid inputs are handled gracefully using exception handling
- The system prevents crashes due to wrong input formats
- User-friendly error messages are displayed using dialog boxes
- Runtime failures are managed without terminating the application

---

## Integration of Components

- Login module is seamlessly connected to the dashboard
- Transaction modules (withdraw, deposit, balance inquiry) update shared data correctly
- Logout resets the session and returns to the login screen

---

## Event Handling & Processing

- Button actions are handled using optimized `ActionListener` implementations
- Centralized event handling ensures better performance and responsiveness
- Duplicate event listeners are avoided

---

## Data Validation

The system validates user input at multiple levels:

- PIN validation (numeric and non-empty)
- Amount validation (positive numeric values only)
- Insufficient balance checks during withdrawal
- Empty input fields are restricted

---

## Code Quality & Innovation

- Clean, modular, and well-structured Java code
- Proper separation of GUI and business logic
- Meaningful class and method naming conventions
- Inline comments added for better readability
- Innovation includes user-friendly validation and robust exception handling

---

## Technologies Used

- Java (JDK 8 or above)
- Java Swing (GUI)
- Object-Oriented Programming (OOP)
- Git & GitHub

---

## Project Structure

ATM-Simulation-System/
├── GUI/
│   ├── src/
│   │   ├── com/atm/model/         (User, Account, Savings, Current, Transaction…)
│   │   ├── com/atm/dao/           (UserDAO, AccountDAO, TransactionDAO)
│   │   ├── com/atm/gui/           (Swing GUI Screens)
│   │   ├── com/atm/exceptions/    (Custom Exceptions)
│   │   └── com/atm/threads/       (Multithreading)
│   ├── run_instructions.txt
│
├── WebApp/
│   ├── JSP/                       (login.jsp, dashboard.jsp)
│   ├── WEB-INF/web.xml
│   └── src/com/atm/web/           (LoginServlet, LogoutServlet)
│
├── sql/
│   └── schema.sql                 (SQLite database schema)
│
├── diagrams/
│   └── UML.txt
│
├── docs/
│   └── additional notes
│
├── presentation.pptx
└── README.md

