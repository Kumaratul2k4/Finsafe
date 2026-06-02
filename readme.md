# FinSafe Wallet

FinSafe Wallet is a simple, console-based Java application that simulates a basic bank account or digital wallet. It provides core banking functionalities such as depositing money, withdrawing money, and viewing a mini-statement of recent transactions.

## Features

- **Account Creation**: Start by creating an account with a user's name and an initial balance.
- **Deposit Funds**: Add money to your wallet. Includes validation to ensure only positive amounts are deposited.
- **Withdraw Funds**: Withdraw money securely. The application checks for sufficient balance and throws a custom `InsufficientFundsException` if the balance is too low.
- **Mini Statement**: Keep track of your finances. View a record of your last 5 transactions along with your current balance.
- **Robust Error Handling**: Handles invalid inputs and mathematical errors gracefully using custom exceptions.

## Project Structure

- `Main.java`: The entry point of the application containing the interactive console menu.
- `Account.java`: The core logic class that manages encapsulation, balances, and the transaction history.
- `InsufficientFundsException.java`: A custom exception class for handling withdrawal errors.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed on your system.

### Running the Application

1. **Compile the code:**
   Open your terminal or command prompt, navigate to the project directory, and compile the Java files:
   ```bash
   javac Main.java Account.java InsufficientFundsException.java
   ```

2. **Run the application:**
   Execute the compiled `Main` class:
   ```bash
   java Main
   ```

## Usage Example

Upon running the application, you'll be prompted to enter your name and initial balance:

```text
Enter Account Holder name: John Doe
Enter Initial balnace: 1000

 -----FineSafe Wallet-----
1. Deposit
2. Withdraw
3. View Mini Statement
4. Exit
Enter your choice: 
```

Select the corresponding number to perform operations on your FinSafe Wallet.
