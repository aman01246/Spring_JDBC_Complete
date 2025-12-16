🏦 Bank Account Management System (Spring JDBC)

A console-based Bank Account Management System built using Core Spring + Spring JDBC.
This application demonstrates CRUD operations, transaction management, and database interaction using NamedParameterJdbcTemplate with Java-based configuration.

📌 Features

➕ Create new bank accounts

✏️ Update account balance

❌ Delete bank accounts

🔍 View account by account number

📋 View all accounts

🔁 Transfer money between accounts (transactional & safe)

⚙️ Externalized database configuration using properties file

🧱 Project Architecture

The project follows a layered architecture:

Model → Repository → Service → Configuration → Main Application

Layers Explained

Model: Represents database entity (Bank_Account)

Repository: Handles database operations using Spring JDBC

Service: Contains business logic and exception handling

Configuration: Manages beans, DataSource, and properties

Main: Console-based user interaction

🛠️ Technologies Used

Java 8+

Spring Core

Spring JDBC

NamedParameterJdbcTemplate

Oracle Database

Maven

JDBC

Properties file configuration

🗂️ Package Structure
com.bank_account
│
├── module
│   └── Bank_Account.java
│
├── repository
│   ├── BankRepository.java
│   ├── BankRepositoryImp1.java
│   └── BankRowMapper.java
│
├── service
│   └── BankService.java
│
├── BankConfig.java
└── BankApplication.java

🔐 Database Configuration
📄 db.properties

Located in: src/main/resources/db.properties

jdbc.driver=oracle.jdbc.OracleDriver
db.url=jdbc:oracle:thin:@localhost:1521:orcl
db.username=amanadvjava
db.password=aman

⚙️ Spring Configuration Highlights

Java-based configuration using @Configuration

Component scanning using @ComponentScan

Externalized configuration using @PropertySource

Dependency Injection via constructor injection

Named SQL parameters using NamedParameterJdbcTemplate

🔁 Transaction Management

Money transfer is handled using:

@Transactional

Guarantees:

✔ Atomicity

✔ Consistency

✔ Automatic rollback on failure

✔ Prevents partial money transfer

Spring rolls back transactions automatically on RuntimeException.

🧠 Key Spring Concepts Used

Dependency Injection (Constructor-based)

Inversion of Control (IoC)

Spring Container

Spring JDBC abstraction

NamedParameterJdbcTemplate

RowMapper

Transaction Management

Externalized Configuration

Layered Architecture

▶️ How to Run the Application

Create the database table:

CREATE TABLE bank_account (
    accountNo VARCHAR2(20) PRIMARY KEY,
    name VARCHAR2(50),
    accountType VARCHAR2(20),
    phone VARCHAR2(15),
    balance NUMBER
);


Update database credentials in db.properties

Run:

BankApplication.java


Use the console menu to perform operations.

📸 Sample Console Menu
1) Add Bank Details
2) Update Bank Details
3) Delete Bank Details
4) View Account By AccountNo
5) View All Accounts
6) Transfer Amount
7) Exit

🚀 Future Enhancements

Convert to Spring Boot

Add REST APIs

Add JUnit & H2 testing

Implement connection pooling (HikariCP)

Add exception hierarchy

Add logging support

👨‍💻 Author

Aman Kumar
Spring JDBC | Core Java | Backend Developer

⭐ Conclusion

This project demonstrates real-world Spring JDBC usage with clean architecture, transaction safety, and best practices.
It is suitable for learning, practice, and interview preparation.
