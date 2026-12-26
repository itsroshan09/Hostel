# Hostel Management System

A Java Swing desktop application for room inventory, student residence, fees and employee records. The interface uses JDBC to persist changes in MySQL.

## How it works

| Source | Responsibility |
| --- | --- |
| [HostelManagementSystem.java](HostelManagementSystem.java) | Builds the Swing panels, handles events and issues SQL updates. |
| [images/Add a Room.png](images/Add%20a%20Room.png) | One of the interface assets loaded relative to the working directory. |

## Local setup

Install a JDK, MySQL and MySQL Connector/J. Configure the JDBC connection in the source for a disposable local database. The existing URL targets `java` on port 3306.

The schema is not bundled. Reconstruct the tables and column order from the SQL statements before running the database screens. Place the driver at `lib/mysql-connector-j.jar` and run from the root on Windows.

```powershell
javac HostelManagementSystem.java
java -cp ".;lib/mysql-connector-j.jar" HostelManagementSystem
```

On Linux or macOS replace the classpath separator `;` with `:`.

## Walkthrough

Follow the room form into the insert on `room(roomnum, available)`. Next, trace student creation and departure through `student` and `lstudent`. Employee records use the corresponding `emp` and `lemployee` tables.
