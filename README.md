# Bank Fixed Assets Management System

## Developer Information
- **Name:** Aderinlewo Sijibomi
- **Location:** Lagos, Nigeria

## Project Description
A Java web application that displays bank fixed assets data from a PostgreSQL database. Built using NetBeans IDE with JSP and Servlets.

## Technologies Used
- Java 11
- JSP (JavaServer Pages)
- Servlets
- PostgreSQL Database
- Apache Tomcat 9.0
- NetBeans IDE 28

## Project Structure
```
NetFussion_Assesment/
├── src/java/
│   ├── db.properties                    # Database configuration
│   ├── data.csv                         # CSV data file
│   └── com/netfussion/
│       ├── dao/AssetDAO.java            # Database access
│       ├── model/BankFixedAsset.java    # Data model
│       ├── servlet/AssetServlet.java    # Web controller
│       └── listener/AppInitializer.java # Auto DB setup
├── web/
│   ├── index.jsp                        # Main page
│   └── WEB-INF/
│       ├── web.xml                      # Web configuration
│       └── lib/                         # Libraries
├── lib/                                 # JAR dependencies
└── sql/create_database.sql              # SQL backup
```

## Database Configuration
Edit `src/java/db.properties`:
```
db.url=jdbc:postgresql://localhost:5432/netfussion_assesement
db.user=postgres
db.password=your_password
```

## Features
- Displays developer name and location at the top
- Shows bank fixed assets data in a styled table
- Auto-creates database table on first run
- Auto-imports CSV data if table is empty
- Responsive dark-themed UI

## How to Run
1. Install PostgreSQL and create database `netfussion_assesement`
2. Open project in NetBeans IDE
3. Add Apache Tomcat 9.0 server
4. Right-click project → Run
5. Access at: http://localhost:8080/NetFussion_Assesment

## Data Fields
| Field | Description |
|-------|-------------|
| Category ID | Asset category code |
| Assets Name | Name of the asset |
| Assets Amount | Value in Naira (₦) |
| Duration | Asset duration in months |
| Purchased Date | Date of purchase |
| Branch | Bank branch location |
| Status | OPEN or CLOSED |

## License
This project was created for NetFussion Technical Assessment.

