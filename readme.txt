This project is a console-based ATM system developed in Java using Object-Oriented Programming (OOP) principles. It simulates real-world banking operations such as account creation, deposits, withdrawals, transfers, and transaction tracking.

🚀 Features
✅ Create a new bank account
💰 Deposit money
💸 Withdraw money
📊 Check account balance
🔄 Transfer money between accounts
📜 View transaction history
⚠️ Handles invalid inputs and insufficient balance
🧠 Concepts Used
Object-Oriented Programming (OOP)
Classes & Objects
Encapsulation
Collections (HashMap, ArrayList)
Exception Handling
Date & Time (java.util.Date)
Menu-driven program design
📁 Project Structure
Mini_project/
│
├── src/
│   ├── ATMSystem.java      # Main program with menu and operations
│   ├── Bank.java           # Bank account class
│   ├── Transaction.java    # Transaction details class
│   ├── Main.java           # Optional test file
│
└── Mini_project.iml
⚙️ How It Works
🔹 ATMSystem.java
Controls the entire system
Uses HashMap<Integer, Bank> to store accounts
Provides user menu and handles operations
🔹 Bank.java

Represents a bank account

Attributes:

Account holder name
Account number
Balance
Transaction history

Methods:

deposit(amount)
withdraw(amount)
showBalance()
transfer(receiver, amount)
showHistory()
🔹 Transaction.java

Stores transaction details

Attributes:

Type (Deposit, Withdraw, Transfer)
Amount
Date
🔄 Program Flow
User selects an option from the menu
System validates input/account
Performs requested operation
Updates account and transaction history
Displays result
💻 Sample Menu
===== ATM MENU =====
1. Create Account
2. Deposit
3. Withdraw
4. Check Balance
5. Bank Transfer
6. Transaction History
7. Exit
📌 Example Output
Enter Account Number: 101
Enter Name: Varun
Account created successfully!

Enter amount: 5000
₹5000 deposited successfully!

Current Balance: ₹5000