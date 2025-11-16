
---

# ✅ **2. report.md (paste this exactly)**

```markdown
# Project Report – ATM Simulation (Java)

## 1. Introduction
This project implements a console-based ATM simulation system using Java. The goal is to demonstrate core OOP concepts, user authentication, banking operations, and simple data persistence using text files. The system supports both user-level and admin-level operations.

---

## 2. Objectives
- Implement a modular ATM system using Java.
- Use Object-Oriented Programming concepts (classes, objects, encapsulation).
- Store and load account data using file I/O.
- Handle deposits, withdrawals, balance checks, and mini statements.
- Implement admin-level account creation and user management.

---

## 3. System Architecture

### 3.1 Class Overview

#### **Account.java**
- Stores username, PIN, balance.
- Stores transaction history.
- Handles deposit/withdraw operations.
- Provides serialization/deserialization for file storage.

#### **Bank.java**
- Manages all accounts.
- Loads and saves account data to `data/accounts.txt`.
- Handles authentication.
- Provides admin functions like listing and creating users.

#### **Main.java**
- Provides console-based UI.
- Handles user menu and admin menu interactions.

---

## 4. Implementation Details

### 4.1 Technology Stack
- **Java 20**
- File-based storage (no DB)
- Optional: Maven for build support

### 4.2 Persistence
Accounts are stored in:


### 4.3 Transaction Handling
The last 5 transactions are shown as a mini-statement.

---

## 5. Sample Workflows

### User Login → Deposit → Mini Statement Workflow:
1. User enters username & PIN
2. Application loads account
3. User deposits an amount
4. Balance updates
5. Mini-statement displays last transactions

### Admin Workflow:
1. Admin logs in using `admin/0000`
2. Creates new users
3. Lists all registered users

---

## 6. Testing
Basic tests include:
- Invalid login handling
- Withdrawal with insufficient balance
- Deposit with positive amount
- PIN change validation
- Admin account creation

---

## 7. Limitations
- File-based storage (not suitable for large systems)
- No encryption for stored PINs
- No concurrent access handling

---

## 8. Future Enhancements
- Use of a relational database (MySQL, SQLite)
- GUI-based interface (JavaFX or Swing)
- Encrypted PIN storage
- Transaction timestamps
- Exporting statements as PDF

---

## 9. Conclusion
The ATM Simulation demonstrates fundamental OOP concepts, file handling, user authentication, and modular software design. It is suitable for academic submissions, Java learning, and portfolio projects.

