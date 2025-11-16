# ATM Simulation (Java)

A console-based ATM simulation system implemented in Java using Object-Oriented Programming principles.  
This project demonstrates user authentication, balance management, deposits, withdrawals, mini statements, and admin-level operations such as adding new users.

---

## 🚀 Features

### 👤 User Functions
- Secure login using **username + PIN**
- **Balance inquiry**
- **Deposit money**
- **Withdrawal**
- **Mini-statement** (last 5 transactions)
- **Change PIN**

### 🛠 Admin Functions
- Admin login
- Create new user accounts
- List all users

---

## 🧱 Project Structure


---

## ▶️ How to Run

### **Option 1: Java (No Maven)**
From project root:

```bash
javac --release 20 -d out src/com/atm/*.java
java -cp out com.atm.Main
