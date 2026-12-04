# CampusFix – College Complaint & Issue Tracking System

CampusFix is a Java-based desktop application designed to simplify the process of submitting, managing, and tracking college-related complaints. It provides separate interfaces for students and administrators, making complaint management more organized, transparent, and efficient.

## Features

### Student Module
- Student registration and login
- Secure password hashing
- Submit complaints with category, location, and description
- View personal complaints
- Search and track complaints
- View complaint status and update history
- Receive notifications when complaint status changes
- Track read and unread notifications

### Admin Module
- Separate administrator login
- View and manage student complaints
- Search, filter, and sort complaints
- Update complaint status
- Add remarks to complaint updates
- View complaint history
- Analytics and reports
- Export complaint data to CSV

### Security Features
- Role-based access control (STUDENT and ADMIN)
- Complaint ownership verification
- Student-specific notification access
- Protection against unauthorized complaint updates
- Password hashing using PBKDF2WithHmacSHA256

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical User Interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency management and build |
| CSV | Report export |

## Project Structure

```text
CampusFix/
│
├── src/
│   └── main/
│       └── java/
│           ├── com/campusfix/
│           │   ├── App.java
│           │   ├── dao/
│           │   ├── model/
│           │   ├── ui/
│           │   └── util/
│           │
│           ├── AdminRoleSecurityTest.java
│           ├── AuthRoleSecurityTest.java
│           ├── NotificationIsolationTest.java
│           └── OwnershipSecurityTest.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## Requirements

- Windows 10/11 or another supported desktop operating system
- Java JDK compatible with the Maven compiler configuration
- Apache Maven
- MySQL Server
- Visual Studio Code or IntelliJ IDEA

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/sameerdholpuria73-sys/CampusFix.git
```

### 2. Open the project

```bash
cd CampusFix
```

### 3. Create the MySQL database

Open MySQL Workbench or MySQL Command Line and execute:

```sql
CREATE DATABASE campusfix1_db;
```

Create the required application tables and relationships using the project's database schema.

### 4. Configure database connectivity

Open:

```text
src/main/java/com/campusfix/util/DBConnection.java
```

Configure your local MySQL connection.

Use your own database username and password. Do not publish real credentials in GitHub.

### 5. Build the project

```bash
mvn clean compile
```

### 6. Run the application

Student Login:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.campusfix.ui.LoginFrame"
```

Admin Login:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.campusfix.ui.AdminLoginFrame"
```

## Security Testing

The project includes standalone security test classes:

- OwnershipSecurityTest
- NotificationIsolationTest
- AdminRoleSecurityTest
- AuthRoleSecurityTest

Run individual tests using Maven:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=OwnershipSecurityTest"
```

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=NotificationIsolationTest"
```

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=AdminRoleSecurityTest"
```

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=AuthRoleSecurityTest"
```

## Future Improvements

- Email notifications
- Password reset functionality
- Advanced analytics dashboard
- Cloud database integration
- Improved UI and user experience

## Developer

**Sameer Dholpuria**

BCA Student | Java Developer

GitHub: [sameerdholpuria73-sys](https://github.com/sameerdholpuria73-sys)

---

If you find this project useful, consider giving the repository a ⭐ star.

**CampusFix – Making Campus Complaint Management Easier!**