# 👨‍💼 Employee Management System

<p align="center">

<img src="https://img.shields.io/badge/Java-17%2B-orange.svg">
<img src="https://img.shields.io/badge/OOP-Concepts-blue.svg">
<img src="https://img.shields.io/badge/Collections-ArrayList-purple.svg">
<img src="https://img.shields.io/badge/Payroll-Management-green.svg">
<img src="https://img.shields.io/badge/Attendance-Tracking-red.svg">
<img src="https://img.shields.io/badge/CLI-Application-black.svg">
<img src="https://img.shields.io/badge/Status-Completed-success.svg">
<img src="https://img.shields.io/badge/License-Educational-yellow.svg">

</p>

---

## 📌 Overview

The **Employee Management System** is a Java-based command-line application designed to manage employee records and perform basic payroll and employee analysis.

The system allows users to add, view, search, update, and delete employee records. It also provides salary calculations, bonus and deduction calculations, attendance tracking, department filtering, salary sorting, employee statistics, and payroll reports.

The project is designed to demonstrate practical **Java Object-Oriented Programming (OOP)** concepts and problem-solving skills.

---

## 🎬 Project Demo

A professional workplace-related GIF can be used to visually introduce the project:

![Employee Management](https://media.giphy.com/media/l0HlNaQ6gWfllcjDO/giphy.gif)

> The GIF is a visual illustration. The actual project is a Java command-line application.

---

## ✨ Features

* 👨‍💼 Add employee records
* 👀 View all employees
* 🔎 Search employee by ID
* ✏️ Update employee information
* 🗑️ Delete employee records
* 💰 Calculate employee payroll
* 🎁 Calculate performance-based bonus
* 📉 Calculate salary deductions
* 💵 Calculate net salary
* 🏢 Filter employees by department
* ↕️ Sort employees by salary
* 🔤 Sort employees by name
* 📊 Generate employee statistics
* 🏆 Find highest-paid employee
* 📉 Find lowest-paid employee
* 📅 Generate attendance report
* 🧹 Clear all employee records
* ⚠️ Validate user input
* 🔢 Validate attendance percentage
* 🛡️ Handle invalid numeric input
* 📋 Display structured employee reports

---

## 🛠️ Technologies Used

* ☕ Java
* 🧱 Object-Oriented Programming
* 📦 `ArrayList`
* 🔄 `Comparator`
* 🔍 Java Streams
* ⌨️ `Scanner`
* ⚠️ Exception Handling
* 🔁 Loops
* 🔀 Conditional Statements
* 🧩 Classes and Objects
* 🔐 Encapsulation
* 📊 Data Processing

---

## 📂 Project Structure

```text
employee-management-system-java/
│
├── EmployeeManagementSystem.java
└── README.md
```

### `EmployeeManagementSystem.java`

Contains the complete Java application, including the `Employee` class, employee management operations, payroll calculations, attendance analysis, sorting, searching, filtering, and statistics.

### `README.md`

Contains complete documentation and instructions for the project.

---

## 🚀 Getting Started

### Prerequisites

Make sure **Java JDK 17 or later** is installed on your system.

Check the installed version:

```bash
java --version
```

Also verify the Java compiler:

```bash
javac --version
```

No external Java libraries are required.

---

## 📥 Clone the Repository

Clone the repository using:

```bash
git clone https://github.com/aakashp2008/employee-management-system-java.git
```

Navigate to the project directory:

```bash
cd employee-management-system-java
```

---

## ▶️ Run the Application

Compile the Java program:

```bash
javac EmployeeManagementSystem.java
```

Run the application:

```bash
java EmployeeManagementSystem
```

---

## 🔐 Login

This version does **not require a login system**.

The application is designed as a local command-line employee management system.

Future versions can include:

* User registration
* Admin login
* Employee login
* Password protection
* Role-based access
* Secure authentication

---

## 🖥️ Main Menu

When the application starts, the following menu is displayed:

```text
==================================================
          EMPLOYEE MANAGEMENT SYSTEM
==================================================
1.  Add Employee
2.  View All Employees
3.  Search Employee
4.  Update Employee
5.  Delete Employee
6.  Calculate Payroll
7.  Filter by Department
8.  Sort by Salary
9.  Sort by Name
10. Employee Statistics
11. Highest Paid Employee
12. Lowest Paid Employee
13. Attendance Report
14. Clear All Employees
15. Exit
==================================================
Enter your choice:
```

---

## 🧪 Example Input

### Adding an Employee

```text
Enter your choice: 1

--------------- ADD EMPLOYEE ----------------

Employee ID: 104
Employee Name: Aakash Kumar
Department: IT
Designation: Software Developer
Basic Salary: ₹50000
Attendance Percentage (0-100): 95

Employee added successfully.
```

### Searching an Employee

```text
Enter your choice: 3

--------------- SEARCH EMPLOYEE ----------------

Enter Employee ID: 104
```

### Updating an Employee

```text
Enter your choice: 4

--------------- UPDATE EMPLOYEE ----------------

Enter Employee ID: 104

Enter new details:

New Name: Aakash Kumar
New Department: IT
New Designation: Senior Software Developer
New Salary: ₹55000
Attendance Percentage (0-100): 96
```

---

## 📊 Example Output

### Employee Details

```text
---------------------------------------------
Employee ID   : 101
Name          : Arun Kumar
Department    : IT
Designation   : Software Developer
Basic Salary  : ₹45000.00
Attendance    : 95%
Bonus         : ₹6750.00
Deduction     : ₹0.00
Net Salary    : ₹51750.00
---------------------------------------------
```

### Payroll Report

```text
==================================================
                 PAYROLL REPORT
==================================================

---------------------------------------------
ID           : 101
Name         : Arun Kumar
Basic Salary : ₹45000.00
Bonus        : ₹6750.00
Deduction    : ₹0.00
Net Salary   : ₹51750.00

---------------------------------------------
ID           : 102
Name         : Priya Sharma
Basic Salary : ₹35000.00
Bonus        : ₹1750.00
Deduction    : ₹0.00
Net Salary   : ₹36750.00

---------------------------------------------
ID           : 103
Name         : Rahul Raj
Basic Salary : ₹40000.00
Bonus        : ₹4000.00
Deduction    : ₹0.00
Net Salary   : ₹44000.00
```

### Employee Statistics

```text
==================================================
             EMPLOYEE STATISTICS
==================================================

Total Employees     : 3
Total Salary        : ₹120000.00
Average Salary      : ₹40000.00
Highest Salary      : ₹45000.00
Lowest Salary       : ₹35000.00
Average Attendance  : 91.67%
```

### Attendance Report

```text
==================================================
             ATTENDANCE REPORT
==================================================

---------------------------------------------
ID         : 101
Name       : Arun Kumar
Attendance : 95%
Performance: Excellent

---------------------------------------------
ID         : 102
Name       : Priya Sharma
Attendance : 88%
Performance: Satisfactory

---------------------------------------------
ID         : 103
Name       : Rahul Raj
Attendance : 92%
Performance: Excellent
```

---

## 🔍 Analysis

The application performs several types of employee data analysis.

### Payroll Analysis

The system calculates:

```text
Bonus
Deduction
Net Salary
```

Net salary is calculated using:

```text
Net Salary = Basic Salary + Bonus - Deduction
```

### Bonus Analysis

The bonus is calculated based on attendance:

```text
Attendance >= 95%  → 15% Bonus
Attendance >= 90%  → 10% Bonus
Attendance >= 80%  → 5% Bonus
Attendance < 80%   → No Bonus
```

### Deduction Analysis

Employees with attendance below 75% receive a salary deduction according to the implemented payroll rule.

### Salary Analysis

The system can:

* Find the highest-paid employee
* Find the lowest-paid employee
* Calculate average salary
* Calculate total salary
* Sort employees by salary

### Attendance Analysis

The system calculates average attendance and categorizes employee attendance performance.

### Department Analysis

Employees can be filtered according to their department.

---

## 💡 Recommendations

Based on the stored employee information, the system helps users:

* Monitor employee attendance.
* Review salary information.
* Identify the highest-paid employees.
* Identify the lowest-paid employees.
* Analyze department-wise employees.
* Review payroll calculations.
* Monitor attendance-based bonuses.
* Identify employees with attendance warnings.

> These are organizational recommendations based on the employee data entered into the application.

---

## 🧠 Concepts Demonstrated

This project demonstrates important Java programming concepts including:

* Variables
* Data types
* Classes
* Objects
* Constructors
* Encapsulation
* Private fields
* Getters and setters
* Methods
* `ArrayList`
* `Comparator`
* Java Streams
* Lambda expressions
* Searching
* Filtering
* Sorting
* Loops
* Conditional statements
* Exception handling
* Input validation
* Menu-driven programming
* Data processing
* Basic payroll calculations

---

## 🎯 Project Objectives

The main objectives of this project are:

1. Build a practical Java application.
2. Practice Object-Oriented Programming.
3. Manage employee records.
4. Implement CRUD operations.
5. Calculate employee payroll.
6. Calculate bonuses and deductions.
7. Track employee attendance.
8. Filter employees by department.
9. Sort employee records.
10. Generate employee statistics.
11. Practice exception handling.
12. Improve Java problem-solving skills.
13. Build a placement-oriented Java project.

---

## 📚 Learning Outcomes

Through this project, I practiced:

* Developing a real-world Java application.
* Creating classes and objects.
* Applying encapsulation.
* Managing collections using `ArrayList`.
* Using getters and setters.
* Implementing reusable methods.
* Working with `Comparator`.
* Using lambda expressions.
* Using Java Streams.
* Searching employee records.
* Filtering employee data.
* Sorting employee information.
* Performing salary calculations.
* Handling invalid user input.
* Designing menu-driven applications.

---

## ⚠️ Current Limitations

The current version is a local command-line application.

Limitations include:

* No graphical user interface.
* No web interface.
* No database integration.
* Employee data is stored only during program execution.
* No cloud synchronization.
* No user authentication.
* No employee self-service portal.
* No automated notifications.
* No PDF report generation.
* No email integration.

---

## 🔮 Future Enhancements

### Phase 1 — Advanced Java

* File-based employee storage
* CSV export
* PDF payroll reports
* Advanced employee search
* Employee performance tracking
* Leave management
* Department-wise analytics

### Phase 2 — Database

Integrate the application with:

* MySQL
* PostgreSQL
* SQLite

Database tables could include:

```text
Employees
Departments
Attendance
Payroll
Users
Leave Records
```

### Phase 3 — GUI Application

Develop a graphical interface using:

* JavaFX
* Swing

### Phase 4 — Web Application

Develop a web-based version using:

* Spring Boot
* HTML
* CSS
* JavaScript
* REST APIs

### Phase 5 — Advanced Dashboard

Add:

* Employee statistics
* Salary charts
* Attendance charts
* Department analytics
* Payroll summaries
* Performance reports

### Phase 6 — Smart Employee Management

Future versions could include:

* Automated attendance analysis
* Employee performance scoring
* Leave recommendations
* Payroll automation
* Role-based dashboards
* Automated notifications

---

## 🔒 Security Note

The current application is designed for educational and local use.

Important considerations:

* Do not store passwords directly in source code.
* Do not store sensitive employee information unnecessarily.
* Do not commit private employee data to GitHub.
* Use secure authentication in production systems.
* Use environment variables for sensitive credentials.
* Use database security controls for future database versions.
* Protect employee and payroll information from unauthorized access.

---

## 🌟 Why This Project?

Employee information, salary details, attendance, and payroll calculations are common requirements in business applications.

This project provides a simple foundation for understanding how an employee management system can be designed using Java and Object-Oriented Programming.

It combines:

**Employees + Departments + Salaries + Payroll + Attendance + Statistics**

The project also provides a strong foundation for developing a more advanced **HR Management System** or enterprise application using Java and Spring Boot.

---

## 👨‍💻 Author

### Aakash P

**B.Tech Information Technology Student**

### Skills & Interests

* Java
* Python
* C
* SQL
* Data Structures & Algorithms
* Object-Oriented Programming
* Software Development
* Artificial Intelligence
* Web Development

---

## 🔗 GitHub

### Repository

https://github.com/aakashp2008/employee-management-system-java

### GitHub Profile

https://github.com/aakashp2008

---

## ⭐ Support

If you find this project useful for learning, consider giving the repository a ⭐ on GitHub.

Your support helps encourage further development and improvement of the project.

---

## 📄 License

This project is created for educational and learning purposes.

You are free to study, modify, and improve the code for your own learning and projects.

---

## 🎬 Demo GIF Setup

For the best README presentation, record the actual terminal application and save it as:

```text
assets/demo.gif
```

Then use:

```markdown
![Employee Management System Demo](https://github.com/aakashp2008/employee-management-system-java/raw/main/assets/demo.gif)
```

This is recommended because it shows the **actual working application** rather than a generic GIF.

---

⭐ **If this project helped you learn Java and OOP, consider starring the repository!**
