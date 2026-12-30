# Loan Management System (Java Swing + MySQL)

A desktop application for managing borrowers, loan accounts and payments, built with Java Swing and backed by a MySQL database through JDBC.

This version continues my [file-based Java Swing version](https://github.com/m-zethy/JavaSwingProjectOOP). That one began as a university group project. This and the later versions are my own work outside the course, started because I wanted to explore a real database.

## Project Series

1. [Java Swing with file storage](https://github.com/m-zethy/JavaSwingProjectOOP)
2. [**Java Swing with MySQL**](https://github.com/m-zethy/LoanManagementSystem-IntegratedSQL) (you are here)
3. [API in pure Java](https://github.com/m-zethy/LoanManagementSystemAPI-PureJava) (unfinished)
4. [REST API with Spring Boot](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot)
5. [Java Swing client application](https://github.com/m-zethy/LoanManagementSystemAPI-ClientSide)

### What changed from version 1

- Data moved from serialized files to related MySQL tables
- Money and rates use `BigDecimal` instead of `double`
- Interest rates are entered as percentages
- Database writes run inside transactions
- Loans are marked **FULLY PAID** automatically when the balance reaches zero

## Features

- Register borrowers and view each borrower's profile and loans
- Create loan accounts with simple interest or quarterly compound interest
- Record payments by cash, bank transfer or check
- View a loan's details and payment history
- Search borrowers, loan accounts and payments
- See totals and recent payments on the dashboard

## Technologies Used

- Java and Java Swing
- MySQL 8.4
- JDBC with MySQL Connector/J
- NetBeans (Apache Ant project)

## Project Architecture

| Package | Responsibility |
|---|---|
| `GUI` | Screens, cards and dialogs |
| `ManagementClasses` | Business rules, validation and calculations |
| `DomainClasses` | Borrower, loan account and payment objects |
| `DataStorageClasses` | SQL queries and transactions |
| `Database` | Database connection |

`GUI` → `ManagementClasses` → `DataStorageClasses` → MySQL

**Design decisions**

- **SQL is kept in the data classes**, so screens don't build queries.
- **Values are passed through `PreparedStatement` parameters.**
- **Balances are calculated from the payments**, as the loan's total amount minus the sum paid.
- **Credentials come from environment variables**, not the source code.

## Screenshots

*All borrower data shown is sample data.*

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Borrowers
![Borrower list](screenshots/borrowers.png)
![New borrower form (dates use yyyy-MM-dd)](screenshots/new-borrower.png)
![Borrower profile](screenshots/borrower-profile.png)

### Loan Accounts
![Loan accounts](screenshots/loan-accounts.png)
![New loan form](screenshots/new-loan.png)
![Loan details](screenshots/loan-details.png)

### Payments
![Payments](screenshots/payments.png)
![New payment form](screenshots/new-payment.png)

## Database Structure

| Table | Stores |
|---|---|
| `borrowers` | Borrower details and status |
| `loanAccounts` | Loan terms and status; each belongs to a borrower |
| `payments` | Payments; each belongs to a loan account |
| `*_change_sets` | One record per edit: which row, when and by whom |
| `*_audit_logs` | The fields changed in that edit, with old and new values |

Splitting the history into change sets and audit logs means the date and editor are stored once, however many fields belong to that edit. The data layer has methods for recording changes, but no screen uses the editing methods yet.

## Prerequisites

- JDK 26
- MySQL Server 8.4
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) (developed with 26.10.0)
- NetBeans (optional)

## Installation and Setup

```bash
git clone https://github.com/m-zethy/LoanManagementSystem-IntegratedSQL.git
cd LoanManagementSystem-IntegratedSQL
```

Create the database. From Command Prompt (add MySQL's `bin` folder to your PATH if `mysql` isn't recognized):

```bash
mysql -u root -p -e "source database.sql"
```

This creates the `loaning_system` database and its tables. Run it once, on a setup that doesn't have these tables yet.

## Configuration

Set these environment variables. `.env.example` shows the format, but the app does **not** read a `.env` file.

| Variable | Example |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/loaning_system` |
| `DB_USERNAME` | your MySQL username |
| `DB_PASSWORD` | your MySQL password |

## How to Run

**NetBeans:** set the variables in Windows, restart NetBeans, open the project, replace the Connector/J entry under **Libraries** with your own copy of the JAR, then click **Run Project**.

**PowerShell:**

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/loaning_system"
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
$jar="C:\path\to\mysql-connector-j.jar"

javac -d out -cp $jar (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp "out;$jar" loanmanagementsystem.LoanManagementSystem
```

> The `Database` package also holds early test classes. `BorrowerInsertTest` deletes a payment record despite its name, so don't run it.

## Learning Objectives and Key Implementations

The hardest part of MySQL for me was the syntax. Declarative programming was unfamiliar, so the commands were hard to memorize.

I learned to work with `SELECT`, `FROM`, `WHERE`, `JOIN`, `SUM`, `COALESCE`, `AS`, `INSERT`, `UPDATE`, `DELETE`, `ALTER`, `CHECK`, keys and constraints.

In the application I put this into practice with:

- Related tables using primary and foreign keys
- JDBC queries with prepared statements
- Commit and rollback handling
- Separate history tables, as a step toward normalized audit records

## Known Limitations

**Loans and payments**

- Choosing **Months** or **Weeks** fails, because the `BigDecimal` division has no rounding rule.
- A payment larger than the remaining balance is not blocked.
- The borrower profile shows the loan's total amount under "Outstanding Balance". The loan details screen shows the correct remaining balance.
- `decimal(5,2)` rounds some rates: 5.5% is stored as 0.06 (6%).
- Borrowers stay **ACTIVE** after their loans are fully paid.
- A payment and the status update that follows it are separate transactions.

**Editing and history (not yet available from the screens)**

- Audit column names in the code differ from the tables for loans and payments.
- Payment deletion expects a `loanAccountOutstandingBalance` column that doesn't exist.
- `payment_change_sets` references `loanAccounts` instead of `payments`.

**Interface**

- Some footers read "Total Borrowers" on screens that don't list borrowers.
- The payment dialog is titled "Add Borrower Account" and its button reads "Create Account".

## Future Improvements

- Fix the limitations above
- Add screens for editing records and viewing their history
- Add automated tests for loan calculations
