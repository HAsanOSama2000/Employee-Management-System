# Employee Management System 🏢

A robust, desktop-based Employee Management System developed using **Java Swing**. This application provides a user-friendly graphical interface to manage employee records, utilizing **JDBC** for seamless integration with a **Microsoft SQL Server** database.

> **🎓 Academic Context:**  
> This project was developed as part of a 3rd-semester university assignment for the course *"Objektorientierte Programmierung II: Datenstrukturen und Java-Klassenbibliothek"* (Object-Oriented Programming II: Data Structures and Java Class Library).  
> **Date of Submission:** January 18, 2024  
> **Achieved Grade:** 1.3 (Excellent)

---
## 🌟 Features

This application implements full CRUD (Create, Read, Update, Delete) functionality:
* **Add Employees:** Register new employees with personal details, contact information, education, and salary. Automatically generates a unique Employee ID.
* **View Records:** Search for specific employees by their ID or view the entire employee directory in a structured, sortable data table.
* **Update Information:** Modify existing employee data (e.g., updating salaries, addresses, or contact information).
* **Remove Employees:** Safely delete employee records from the database.
* **Print Functionality:** Direct printing of the employee data table.

## 🛠️ Tech Stack

* **Language:** Java (JDK 15+)
* **GUI Framework:** Java Swing / AWT
* **Database:** Microsoft SQL Server
* **Database API:** JDBC
* **Additional Libraries:**
  * `jcalendar.jar` (for date picking UI)
  * `rs2xml.jar` (DbUtils for parsing ResultSets to JTable models)

## 🚀 Getting Started

### Prerequisites
To run this project locally, you will need:
* Java Development Kit (JDK) installed.
* Microsoft SQL Server installed and running.
* The required `.jar` files added to your project's build path/classpath.

### Database Setup
1. Open your SQL Server Management Studio (SSMS).
2. Create a new database named `Mitarbeitermanagementsystem`.
3. Create the `Mitarbeiter` table (ensure the schema matches the fields: Name, Vorname, Geburtstag, Gehalt, Adresse, Telefon, Email, Bildung, MitarbeiterID).

### Configuration
Update the database connection string in the `Connect.java` file with your local SQL Server credentials:

```java
String connectionString = "jdbc:sqlserver://YOUR_SERVER:1433;databaseName=YOUR_DATABASENAME;user=YOUR_USERNAME;password=YOUR_PASSWORD;TrustServerCertificate=True;";
