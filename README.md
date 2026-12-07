# Banking Management System

A Java-based web application that demonstrates core banking operations
using Core Java, JDBC, Servlets, JSP, and MySQL.

> **Note:** This is an educational portfolio project. It is not intended
> for real banking or production use.

## Features

-   Customer registration and login
-   Password hashing and verification using PBKDF2
-   Session-based login and logout
-   Create and view customer accounts
-   Support for Savings and Current account types
-   Deposit money into an account
-   Withdraw money with an insufficient-balance check
-   View transaction history for customer accounts
-   Account ownership validation before account operations

## Technology Stack

-   Java 17
-   JDBC
-   Java Servlets (`javax.servlet`, compatible with Tomcat 9)
-   JSP
-   MySQL
-   Apache Tomcat 9
-   Eclipse IDE
-   MySQL Connector/J

## Project Structure

``` text
BankingManagementSystem/
├── src/main/java/
│   └── com/banking/
│       ├── controller/
│       ├── dao/
│       ├── model/
│       ├── service/
│       └── util/
├── src/main/webapp/
│   ├── WEB-INF/
│   │   └── lib/
│   └── *.jsp
└── .gitignore
```

## Prerequisites

Install the following before running the application:

-   JDK 17
-   Eclipse IDE with web development tools
-   Apache Tomcat 9
-   MySQL Server
-   MySQL Connector/J

## Database Setup

1.  Start MySQL.
2.  Create the database:

``` sql
CREATE DATABASE banking_db;
USE banking_db;
```

3.  Create the required tables:

``` sql
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE accounts (
    account_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    account_number VARCHAR(30) NOT NULL UNIQUE,
    account_type VARCHAR(20) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    CONSTRAINT fk_accounts_customer
        FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    account_id INT NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transactions_account
        FOREIGN KEY (account_id) REFERENCES accounts(account_id)
);
```

## Database Configuration

The application reads the database username and password from
environment variables. Set these on your computer before starting
Eclipse/Tomcat:

-   `BANKING_DB_USER` --- your MySQL username
-   `BANKING_DB_PASSWORD` --- your MySQL password

The JDBC URL in `DBConnection.java` is configured for a local MySQL
server:

``` text
jdbc:mysql://localhost:3306/banking_db
```

Do not commit database passwords, `.env` files, or other secrets to
GitHub.

## Run the Application

1.  Clone or download this repository.
2.  Import the project into Eclipse as an existing web project / Dynamic
    Web Project, as appropriate for the project configuration.
3.  Configure Apache Tomcat 9 in Eclipse.
4.  Add MySQL Connector/J to the application's `WEB-INF/lib` directory
    if it is not already included.
5.  Create the `banking_db` database and tables using the SQL above.
6.  Set `BANKING_DB_USER` and `BANKING_DB_PASSWORD`.
7.  Start the project on Tomcat.
8.  Open the application using the local URL shown by Eclipse/Tomcat,
    for example:

``` text
http://localhost:8081/BankingManagementSystem/
```

The port and context path may differ depending on your local server
configuration.

## Learning Outcomes

This project provides practical experience with:

-   Java classes, objects, and layered application structure
-   JDBC connections, `PreparedStatement`, and `ResultSet`
-   DAO and Service layers
-   Servlet request handling and JSP pages
-   HTTP sessions for login state
-   MySQL table relationships and SQL operations
-   Basic validation and exception handling

## Author

Ramadevi Mahamkali

GitHub: https://github.com/devi576
