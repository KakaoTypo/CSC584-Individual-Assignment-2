# Profile Management System (CSC584 Individual Assignment)

A Java EE web application built with Servlets, JSP, and Java DB (Apache Derby) for managing student profile records with full CRUD and search functionality.

## Student Information
* **Name:** [Your Name]
* **Student ID:** [Your Student ID]
* **Course:** CSC584 – Enterprise Programming

## Features
* **Create Profile (`index.html` -> `ProfileServlet` -> `profile.jsp`):** Submit student details (Student ID, Name, Programme, Email, Hobbies, and Brief Introduction) and save them to the database.
* **View All Profiles (`ProfileServlet?action=list` -> `viewProfiles.jsp`):** Display all stored student records in a structured table.
* **Search Profiles (`ProfileServlet?action=search`):** Filter records dynamically by Student ID or Name.
* **Delete Profile (`ProfileServlet?action=delete`):** Remove existing records from the database.

## Screenshots

### 1. Profile Submission Form (`index.html`)
![Profile Submission Form](Screenshot%202026-12-05%20013457%20(add).png)

### 2. Submitted Profile Confirmation (`profile.jsp`)
![Profile Confirmation](Screenshot%202026-12-05%20013527%20(view).png)

### 3. View & Search Profiles (`viewProfiles.jsp`)
![View All Profiles](Screenshot%202026-12-05%20013344%20(record).png)

## Tech Stack
* **Frontend:** HTML5, CSS3, JSP
* **Backend:** Java Servlets, JavaBeans (`model.ProfileBean`), JDBC
* **Database:** Java DB (Apache Derby)
* **Application Server:** GlassFish Server 4.1.1
* **IDE:** Apache NetBeans

## Project Structure
## Project Structure
```text
CSC584-Individual-Assignment-1/
├── src/
│   └── java/
│       ├── ProfileServlet.java       # Main controller handling CRUD & search requests
│       └── model/
│           └── ProfileBean.java      # JavaBean representing student profile data
├── web/
│   ├── index.html                    # Profile submission form
│   ├── profile.jsp                   # Confirmation view after submitting a profile
│   ├── viewProfiles.jsp              # Table view with search and delete actions
│   └── style.css                     # Application styling
├── screenshots/                      # Application UI screenshots
│   ├── form.png
│   ├── profile.png
│   └── list.png
├── nbproject/                        # NetBeans project configuration
├── build.xml                         # Ant build script
├── schema.sql                        # Database table creation script
└── README.md
```
## Database Setup

1. Start the **Java DB** server in NetBeans (**Services -> Databases -> Java DB -> Start Server**).
2. Connect to the database:
   * **JDBC URL:** `jdbc:derby://localhost:1527/StudentProfilesDB`
   * **Username:** `app`
   * **Password:** `app`
3. Execute `schema.sql` (or run the SQL below) to create the `PROFILE` table:

```sql
CREATE TABLE APP.PROFILE (
    STUDENTID VARCHAR(20) PRIMARY KEY,
    NAME VARCHAR(100) NOT NULL,
    PROGRAMME VARCHAR(100) NOT NULL,
    EMAIL VARCHAR(100) NOT NULL,
    HOBBIES VARCHAR(255),
    INTRODUCTION VARCHAR(500)
);
```

## How to Run

1. Open the project in **NetBeans IDE**.
2. Ensure **Java DB** is started and connected to `StudentProfilesDB`.
3. Right-click the project -> **Clean and Build**.
4. Right-click the project -> **Run** to deploy on **GlassFish Server** and launch `index.html` in your browser.lassFish Server and launch index.html in your browser.
