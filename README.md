# Employee Payroll & Attendance Management System (Java Console Application)

> **Simple Java console application** integrated with **MySQL** to manage employees, attendance, and payroll.

---

## Overview

This is a Java console-based project that provides basic CRUD for employee data, attendance tracking (using proper MySQL `DATE` format), and payroll generation based on present days.

---

## Features

### Employee Management

* Add employee
* View all employees
* Update employee
* Delete employee

### Attendance Management

* Mark attendance (Present / Absent)
* Stores date in `YYYY-MM-DD` format
* View attendance records

### Payroll Management

* Calculate salary using `salary_per_day * present_days`
* Store monthly payroll summaries
* Display generated payroll

---

## Technology Stack
**Language  - Java**\
**Database  - MySQL**\
**JDBC Driver -  mysql-connector-j-9.x**\
**Tools      -   Github / VS Code**

---

## Running the Application

1. Add MySQL Connector

Place the JDBC driver inside your project (example filename):

```
mysql-connector-j-9.x.x.jar
```

2. Update DB connection in `DBConnection.java`

```java
private static final String URL = "jdbc:mysql://localhost:3306/db_name";
private static final String USER = "root";
private static final String PASS = "your_mysql_password";
```

3. Compile & run

```bash
javac Main.java
java Main
```
---

## Future Enhancements

* PDF / Excel payroll export
* Leave & overtime calculation
* Admin login system
* Automatic monthly payroll generation

---

## Author

**Sugavaneshwaran R**\
**B.E Computer Science & Engineering**\
**Sri Krishna College of Technology, Coimbatore**
