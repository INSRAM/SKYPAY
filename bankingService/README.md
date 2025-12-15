# Banking Service

This project is a simple Java-based application that simulates core banking service
functionalities such as **deposits, withdrawals, and statement printing**.
It is designed to demonstrate clean business logic, exception handling, and a basic
banking workflow.


##  Project Structure

The project follows standard Java package conventions:

```

bankingService/

└── src/

└── main/

└── java/

├── Main.java

├── exception/

│     └── BankingServiceException.java

├── model/

│     └── Transaction.java

└── service/

├── Account.java

└── AccountService.java

```


### ✨ Key Components and Functionality

| Class | Type | Description |
|------|------|-------------|
| `Main.java` | Application Entry | Entry point of the application. It creates the account, executes deposits and withdrawals, handles exceptions, and prints the bank statement. |
| `AccountService.java` | Interface | Defines the contract for core banking operations such as opening an account, depositing money, withdrawing money, and printing statements. |
| `Account.java` | Service | Implements `AccountService`. Contains business rules, maintains account balance, validates input, records transactions, and throws domain-specific exceptions. |
| `Transaction.java` | Model | Represents a single financial transaction, including date, amount, and running balance. |
| `BankingServiceException.java` | Exception | Custom runtime exception used to signal domain-specific banking errors such as invalid amounts, insufficient balance, or invalid dates. |


## 🏦 Business Flow

1. Money can be **deposited** into the account.
2. Money can be **withdrawn**, subject to sufficient balance.
3. A **bank statement** can be printed in **reverse chronological order**.
4. Invalid operations throw `BankingServiceException`, which is handled at the application level so that execution can continue.


## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later



### 🔧 Compile and Run (Without Maven)

From the `bankingService` directory:

#### Compile all source files
```bash
javac -d out $(find src/main/java -name "*.java")
````

#### Run the application

```bash
java -cp out main.java.Main
```



## 📄 Sample Output

```
Welcome to the Banking Service!
Deposit Failed: Amount must be positive.
Deposited 2000 on 13/01/2012. New Balance: 2000
Withdrew 500 on 14/01/2012. New Balance: 1500

DATE | AMOUNT | BALANCE
14/01/2012 | -500 | 1500
13/01/2012 | 2000 | 2000
```

---

## 📝 Notes

* The application intentionally uses **exceptions for validation and business rule enforcement**.
* Exceptions are thrown from the service layer and handled at the application entry point.
* No external libraries, databases, or frameworks are used, as per the technical test requirements.
* The project is designed for clarity, correctness, and ease of review.


## 📌 Author

Developed as part of a technical assessment to demonstrate Java backend design,
exception handling, and basic banking domain modeling.
