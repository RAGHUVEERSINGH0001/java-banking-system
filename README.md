# Java Banking System

A simple console-based banking system built using Core Java.

This project was made to practice:

* Object-Oriented Programming
* Multithreading
* Thread safety using ReentrantLock
* Java Collections
* Service-based project structure

## Features

* Create Account
* Check Balance
* Deposit Money
* Withdraw Money
* Transfer Money
* PIN Verification
* Thread-safe transactions using ReentrantLock

## Technologies Used

* Java
* OOP Concepts
* Multithreading
* ReentrantLock
* ArrayList


## Project Structure

```text
src
 ├── entity
 │     ├── Account.java
 │     ├── Customers.java
 │     ├── Transaction.java
 │
 ├── service
 │     ├── BankingService.java
 │     ├── TransactionService.java
 │
 └── Main.java
```

## Concepts Used

### OOP

* Encapsulation
* Constructors
* Objects and Classes
* Service Layer Design

### Multithreading

* Thread-safe account operations
* Locking using ReentrantLock
* Preventing race conditions during transactions

## How Transactions Are Made Safe

Each account has its own ReentrantLock.

Before updating balance:

```java
account.getLock().lock();
```

After transaction completes:

```java
account.getLock().unlock();
```

This prevents multiple threads from changing the same account balance at the same time.

## How to Run

1. Clone the repository

```bash
git clone https://github.com/RAGHUVEERSINGH0001/java-banking-system.git
```

2. Open project in IntelliJ IDEA

3. Run Main.java

## Sample Menu

```text
===== BANK MENU =====
1. Create Account
2. Check Balance
3. Deposit
4. Withdraw
5. Transfer
6. Exit
```

## Future Improvements

* Transaction History
* JDBC + MySQL Integration
* Login System
* Interest Calculation
* Exception Handling
* File Storage

## Author

Raghuveer Singh
