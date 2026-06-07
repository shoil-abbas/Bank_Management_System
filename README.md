# Bank Management System (Java)

A simple console-based banking management application that lets you:

- Create bank accounts
- Deposit money
- Withdraw money
- Check account balance
- Transfer funds between accounts
- View transaction history
- View account details and all accounts

## Features

- Unique auto-generated account numbers (starting from `1001`)
- Transaction history stored per account (timestamped)
- Basic validation (e.g., insufficient balance, invalid transfer amount)

## Project Structure

- `src/Main.java` — Console menu (user input + navigation)
- `src/AccountManager.java` — Core business logic for managing accounts and operations
- `src/Account.java` — Account model (balance, transactions, deposit/withdraw, display)
- `src/Transaction.java` — Transaction record (type, amount, date/time)

## How to Run

### Using an IDE (recommended)
1. Open the project folder in VSCode/IntelliJ/Eclipse.
2. Compile and run `src/Main.java`.

### Using the Command Line
From the project root:
1. Compile:
   ```bash
   javac -d bin src/*.java
   ```
2. Run:
   ```bash
   java -cp bin Main
   ```

## Menu Options

1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Balance
5. Transfer Funds
6. Transaction History
7. View Account Details
8. View All Accounts
9. Exit

## Notes

- This is a learning/demo project: it runs in-memory (data is lost when the program exits).
- Transactions are recorded for deposits, withdrawals, and transfers.

## Example Usage

1. Create an account (enter name and initial balance)
2. Deposit to account number
3. Withdraw from account number
4. Transfer between two accounts
5. View transaction history for an account

