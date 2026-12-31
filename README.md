# 🎫 Support Ticket Management System

A Java-based console application designed to manage customer support tickets through a structured, layered architecture. The system demonstrates ticket creation, ticket tracking, customer and support agent management, and ticket analytics using Core Java concepts.

## 🚀 Project Overview

The **Support Ticket Management System** provides a centralized approach to handling customer issues. It follows an industry-inspired architecture with separate layers for models, repositories, services, controllers, validation, and exception handling.

The application currently uses in-memory storage with Java Collections.

## 🛠️ Technology Stack

- **Language:** Java 8
- **IDE:** Eclipse IDE
- **Concepts:** OOP, Collections Framework, Stream API
- **Data Storage:** HashMap (In-Memory)
- **Architecture:** Layered Architecture
- **Exception Handling:** Custom Exceptions
- **Validation:** Custom Validation Classes

## ✨ Key Features

- Create and register support tickets
- View all available tickets
- Find tickets using Ticket ID
- Search tickets using keywords
- Assign tickets to support agents
- Update ticket status
- Close support tickets
- Filter tickets by priority and status
- Customer management
- Support agent management
- Ticket analytics and reports

*Note: The feature list represents the planned project scope. Features will be marked complete as they are implemented and tested.*

## 📂 Project Structure

```text
SupportTicketManagement
│
└── src
    └── main
        └── java
            └── com.company.supportTicket
                │
                ├── model
                │   ├── Ticket.java
                │   ├── Customer.java
                │   └── SupportAgent.java
                │
                ├── enums
                │   ├── Priority.java
                │   └── TicketStatus.java
                │
                ├── database
                │   └── TicketDatabase.java
                │
                ├── repository
                │   ├── TicketRepository.java
                │   ├── TicketRepositoryImpl.java
                │   ├── CustomerRepository.java
                │   ├── CustomerRepositoryImpl.java
                │   ├── SupportAgentRepository.java
                │   └── SupportAgentRepositoryImpl.java
                │
                ├── service
                │   ├── TicketService.java
                │   └── TicketServiceImpl.java
                │
                ├── controller
                │   └── TicketController.java
                │
                ├── dto
                │   ├── TicketRequest.java
                │   └── TicketResponse.java
                │
                ├── exception
                │   ├── TicketNotFoundException.java
                │   └── InvalidTicketException.java
                │
                ├── validation
                │   └── TicketValidator.java
                │
                ├── constants
                │   └── ApplicationConstants.java
                │
                ├── util
                │   └── TicketIdGenerator.java
                │
                └── main
                    └── SupportTicketApplication.java
```

## 🏗️ Architecture

The project follows a layered architecture:

```text
User
  |
  v
Main Application
  |
  v
Controller Layer
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
In-Memory Database
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Model | Represents application entities |
| Database | Maintains in-memory data |
| Repository | Handles data access operations |
| Service | Implements business logic |
| Controller | Connects application input with services |
| Validation | Validates user-provided data |
| Exception | Handles application-specific errors |
| DTO | Transfers request and response data |
| Utility | Provides reusable helper operations |

## 📊 Ticket Priority

| Priority | Description |
|---|---|
| LOW | Minor issue |
| MEDIUM | Normal support request |
| HIGH | Important customer issue |
| CRITICAL | Urgent issue requiring attention |

## 🔄 Ticket Status

- `OPEN`
- `IN_PROGRESS`
- `RESOLVED`
- `CLOSED`

## 💻 Sample Console Output

```text
========================================
     SUPPORT TICKET MANAGEMENT SYSTEM
========================================

1. Create Ticket
2. View All Tickets
3. Find Ticket By ID
4. Search Tickets
5. Exit

Enter your choice: 2

==================== ALL SUPPORT TICKETS ====================

ID       CUSTOMER   ISSUE TITLE          PRIORITY   STATUS
------------------------------------------------------------
1001     101        Payment Failed       HIGH       OPEN
1002     102        Login Problem        MEDIUM     IN_PROGRESS
1003     103        Internet Not Working  CRITICAL   OPEN

Total Tickets: 3
```

## 🧠 Core Java Concepts Used

- Encapsulation and Abstraction
- Interfaces and Implementation Classes
- Constructor Injection
- Collections Framework (HashMap, List)
- Java 8 Stream API
- Lambda Expressions
- Optional
- Enum
- Custom Exception Handling
- Input Validation
- Separation of Concerns

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/gkranjan/Support-Ticket-Management-System.git
```

2. Import the project into Eclipse IDE.
3. Configure Java 8 or a compatible JDK.
4. Locate `SupportTicketApplication.java`.
5. Run the application as a Java Application.
6. Use the console menu to perform operations.

## 🔮 Future Enhancements

- Database integration using MySQL and JDBC
- Spring Boot REST APIs
- User authentication and authorization
- Persistent ticket storage
- Logging framework integration
- Unit testing using JUnit
- Microservices-based architecture

## 👨‍💻 Author

**Gautam Kumar Ranjan**

Java Backend Developer

- GitHub: https://github.com/gkranjan
- LinkedIn: https://www.linkedin.com/in/gkranjan

---

⭐ If you find this project useful, consider giving it a star!
