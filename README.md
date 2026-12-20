# Custom Database Migration Tool

A custom database migration tool developed using Core Java, JDBC and MySQL without using any migration framework like Flyway or Liquibase.

## About the Project

This project is designed to manage database schema changes using custom Java logic.

It automatically reads SQL migration files, checks their execution status, executes pending migrations and maintains migration history in the database.

## Technologies Used

- Java 17
- JDBC
- MySQL
- Maven
- SQL
- IntelliJ IDEA

## Project Structure

```text
custom-migration/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/sonu/custom_migration/
│       │       ├── DBConnection.java
│       │       ├── CustomMigration.java
│       │       └── Main.java
│       │
│       └── resources/
│           └── db.migration/
│               ├── V1__create_employee.sql
│               ├── V2__create_department.sql
│               └── V3__add_salary.sql
│
└── pom.xml
```

## Features

- Custom database migration engine.
- MySQL database connectivity using JDBC.
- Automatically reads SQL migration files.
- Executes migration files in version order.
- Checks already executed migrations.
- Skips previously executed migrations.
- Maintains migration history using `schema_version` table.
- Supports adding new migration files.

## How It Works

1. Connects to the MySQL database.
2. Creates the `schema_version` table if it does not exist.
3. Reads SQL files from the migration folder.
4. Sorts migration files according to their version.
5. Checks whether a migration has already been executed.
6. Executes pending SQL migrations.
7. Saves successful migration versions in the history table.

## Migration File Naming Convention

Migration files follow this naming format:

```text
V1__create_employee.sql
V2__create_department.sql
V3__add_salary.sql
```

- `V1`, `V2`, `V3`: Migration version.
- Double underscore: Separates version and description.
- Remaining text: Migration description.

## Database Configuration

Update the database credentials in `DBConnection.java`.

```java
private static final String url =
        "jdbc:mysql://localhost:3306/migration_db";

private static final String user = "root";

private static final String password = "your_password";
```

Create the database in MySQL:

```sql
CREATE DATABASE migration_db;
```

## How to Run

### Step 1: Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

### Step 2: Open the Project

Open the project in IntelliJ IDEA.

### Step 3: Configure MySQL

Update your MySQL database username and password in `DBConnection.java`.

### Step 4: Maven Dependency

The project uses MySQL Connector/J.

### Step 5: Run the Application

Run `Main.java`.

## Expected Output

First Execution:

```text
Database Connected Successfully

V1 Migration Executed
V2 Migration Executed
V3 Migration Executed

All Migrations Completed!
```

Second Execution:

```text
Database Connected Successfully

V1 Already Executed
V2 Already Executed
V3 Already Executed

All Migrations Completed!
```

## Migration History

The `schema_version` table maintains migration execution records.

| Column | Description |
|---|---|
| version | Migration version |
| description | Migration description |
| installed_on | Migration execution timestamp |

## Important

This is a custom learning project developed without Flyway, Liquibase, Hibernate or Spring Boot.

The migration engine is implemented using Core Java and JDBC.

## Author

Sonu Kumar

Java Backend Developer | Core Java | JDBC | MySQL