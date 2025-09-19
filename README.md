This is a simple Bank Account Management System implemented in Java (OOPs concepts).
It demonstrates Encapsulation, Inheritance, Polymorphism, Abstraction, and Constructors using a menu-driven console application.

Users can create either a Savings Account (with interest & minimum balance rules) or a Current Account (with overdraft facility).

⚙️ Features

Create Savings or Current account

Deposit money

Withdraw money (different rules for Savings & Current)

Check balance

Display account details

Add interest (Savings account only)

Supports overdraft (Current account only)

🛠️ Technologies Used

Java

Object-Oriented Programming (OOPs) concepts

📂 Project Structure
OOPSProj/
│
├── BankAccount.java      # Parent class
├── SavingsAccount.java   # Child class with interest & min balance rule
├── CurrentAccount.java   # Child class with overdraft facility
└── Main.java             # Driver program (menu-driven console)

🚀 How to Run

Clone the repository or download the files.

Open a terminal inside the project folder.

Compile the code:

javac *.java


Run the program:

java Main


Follow the console instructions to create an account and perform operations.

🎯 OOP Concepts Implemented

Encapsulation → Private fields, accessed via methods

Abstraction → Users only interact with simple methods, internal logic hidden

Inheritance → SavingsAccount & CurrentAccount extend BankAccount

Polymorphism → Parent reference holding child object (BankAccount acc = new SavingsAccount(...))

Constructors → Initialize account details

📖 Example Run
----- Create Account -----
Enter Account Holder Name: Alice
Enter Account Number: SAV123
Enter Initial Balance: 2000
Choose Account Type:
1. Savings Account
2. Current Account
Enter choice: 1
Enter Interest Rate (%): 5

----- Bank Menu -----
1. Deposit
2. Withdraw
3. Check Balance
4. Display Account Details
5. Add Interest
6. Exit
Enter choice:

✅ Future Enhancements

Add multiple accounts & store them in a list

File/database storage for account records

GUI or Web-based interface