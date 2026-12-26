# Hostel Management System

A Java Swing desktop application for room inventory, student residence, fees and employee records. The interface uses JDBC to persist changes in MySQL.

## Why I built this

I wanted to learn how a desktop form becomes a persistent record. Hostel management gave me several related examples. A room must exist before a student can be assigned to it, while a departure needs to preserve information after the active entry is removed.

## How it works

| Source | Responsibility |
| --- | --- |
| [HostelManagementSystem.java](HostelManagementSystem.java) | Builds the Swing panels, handles events and issues SQL updates. |
| [images/Add a Room.png](images/Add%20a%20Room.png) | One of the interface assets loaded relative to the working directory. |

## Design decisions and trade-offs

The Swing event handlers issue JDBC statements directly. Room creation checks for an existing room number, and the student form checks the room table before inserting. Passing the existence check does not establish that a bed is available. Capacity would need a separate constraint.

Several inserts omit a column list. JDBC then binds values by position, which makes the original column order important. The following notes document that dependency for anyone reconstructing a local schema.

## Schema reconstruction notes

| Table | Values in binding order |
| --- | --- |
| `room` | `roomnum`, `available` |
| `student` | Mobile, name, father’s name, mother’s name, email, address, college, ID reference, room |
| `lstudent` | Name, mobile, leaving date |
| `emp` | Name, email, mobile, age, ID reference, designation, date |
| `fee` | Name, mobile, email, room, date, amount |

The mapping is inferred from JDBC bindings. The source does not supply the original constraints or complete DDL. Use fictitious identifiers only.

## Local setup

### 1. Get the source

```sh
git clone https://github.com/itsroshan09/Hostel.git
cd Hostel
```

### 2. Prepare the runtime

Install a JDK, MySQL and MySQL Connector/J. Configure the JDBC connection in the source for a disposable local database. The existing URL targets `java` on port 3306.

The schema is not bundled. Reconstruct the tables and column order from the SQL statements before running the database screens. Place the driver at `lib/mysql-connector-j.jar` and run from the root on Windows.

```powershell
javac HostelManagementSystem.java
java -cp ".;lib/mysql-connector-j.jar" HostelManagementSystem
```

On Linux or macOS replace the classpath separator `;` with `:`.

### 3. Configure the demo

Keep the `images` folder next to the source file and launch from that directory. Use a restricted local database account. If the driver cannot load, check that the JAR contains `com.mysql.cj.jdbc.Driver` and matches the classpath filename.

## Walkthrough

Follow the room form into the insert on `room(roomnum, available)`. Next, trace student creation and departure through `student` and `lstudent`. Employee records use the corresponding `emp` and `lemployee` tables.

## What to verify

These are manual checks for a local build.

| Scenario | What to inspect |
| --- | --- |
| Create room 101 twice | Trace the lookup performed before insertion. |
| Enter an unknown room on a student form | Follow the `SELECT COUNT(*)` check on `roomnum`. |
| Record a departure with synthetic data | Inspect the active and departure tables separately for a partial write. |

## What I would improve next

Extract a DAO layer from the Swing event handlers and run database work away from the event dispatch thread. Use explicit column lists, parameterized queries throughout and a single transaction for moving a resident into departure history.
