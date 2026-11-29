# JobTracker – Job Application Tracker

A Java-based web application that helps users manage and track their job applications in one place.

## Features

- Add new job applications.
- View all submitted applications.
- Edit application details.
- Update application status.
- Delete job applications.
- Search and filter applications.
- View application statistics.
- Form validation for required fields and dates.

## Technologies Used

**Backend**
- Java
- Java Servlets (Jakarta Servlet API)
- JDBC

**Frontend**
- HTML
- CSS
- JavaScript

**Database**
- PostgreSQL

**Server**
- Apache Tomcat 10.1

**Tools**
- Eclipse IDE
- Git and GitHub

## Project Structure

```text
JobTracker/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/jobtracker/
│       │       ├── dao/
│       │       ├── model/
│       │       ├── servlet/
│       │       └── util/
│       └── webapp/
│           ├── css/
│           ├── WEB-INF/
│           └── add-application.html
├── .gitignore
└── README.md
```

## Database Configuration

1. Install PostgreSQL.
2. Create a database named `job_tracker`.
3. Configure the required `applications` table.
4. Set the following environment variables in your Tomcat run configuration:

```text
JOBTRACKER_DB_URL=jdbc:postgresql://localhost:5432/job_tracker
JOBTRACKER_DB_USERNAME=your_postgres_username
JOBTRACKER_DB_PASSWORD=your_postgres_password
```

Never commit actual database credentials to GitHub.

## How to Run

1. Clone this repository.
2. Import the project into Eclipse as a Dynamic Web Project.
3. Configure the PostgreSQL database and environment variables.
4. Configure Apache Tomcat 10.1.
5. Run the project on the Tomcat server.
6. Open:

```text
http://localhost:8080/JobTracker/applications
```

## Author

**Chandra Reddy**

- GitHub: https://github.com/chandra9133
- LinkedIn: https://www.linkedin.com/in/chandra14
http://localhost:8080/JobTracker/applications