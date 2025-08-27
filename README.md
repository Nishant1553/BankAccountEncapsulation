# Bank Account Encapsulation Project

## Overview

This project demonstrates the concept of **encapsulation** in Java by implementing a simple Bank Account class. 
The Bank Account stores its balance privately and allows updates only through controlled methods such as deposits and withdrawals. 
This design prevents the account from being overdrawn and ensures the internal state remains consistent.

### What is Encapsulation?

Encapsulation is one of the fundamental principles of Object-Oriented Programming (OOP). It involves hiding the internal state of an object and requiring all interaction to be performed through an object's methods. 
This protects the data from unauthorized access and modification, and allows validation or logic to be applied when data changes.

In this project, the `balance` field is private and can only be modified via `deposit` and `withdraw` methods which perform input validation and prevent invalid operations like withdrawing more than the available balance.

---

## Project Structure

- `src/main/java/org/example/BankAccount.java` - The encapsulated Bank Account class.
- `src/test/java/com/bankTest/BankAccountTest.java` - Tests for BankAccount.
- `src/main/java/org/example/Main.java` - Entry point class.
- `pom.xml` - Maven project descriptor managing dependencies, plugins, and build lifecycle.
- `checkstyle.xml` - Coding style rules used by Maven Checkstyle Plugin.

---

## Build and Test Instructions

To build the project, run the following commands from the project root:

``mvn clean compile``

To run unit tests:

``mvn test``