# Project Introduction

This is an enterprise-level management system based on the Spring Boot framework, which includes multiple modules such as employee management, department management, attendance management, performance management, and salary management. It is suitable for internal enterprise management scenarios.

## Functional Modules

- **Employee Management**: Supports functions such as adding, deleting, editing, and querying employee information, role assignment, and password modification.
- **Department Management**: Supports functions such as adding, deleting, editing, and querying department information.
- **Attendance Management**: Supports functions such as adding, deleting, editing, and querying attendance records, attendance configuration, and attendance statistics.
- **Performance Management**: Supports functions such as adding, deleting, editing, and querying performance information.
- **Salary Management**: Supports functions such as adding, deleting, editing, and querying salary information.
- **Permission Management**: Supports role and permission management.
- **Approval Management**: Supports approval process management.
- **File Upload**: Supports file upload functionality.
- **Login and Registration**: Supports user login and registration functionality.

## Technology Stack

- Spring Boot
- MyBatis Plus
- MySQL
- Redis
- JWT
- Aliyun OSS
- Apache POI

## Installation Steps

1. Clone the project to your local machine:
   ```bash
   git clone https://gitee.com/longwangyang/lwyback.git
   ```
2. Import the project into your IDE (e.g., IntelliJ IDEA).
3. Configure the database connection information (application.yml).
4. Create the database and import the SQL file.
5. Run the project:
   ```bash
   mvn spring-boot:run
   ```

## Usage Instructions

- **Starting the Project**: After starting the project, the default access address is `http://localhost:8080`.
- **API Documentation**: The project provides RESTful APIs, which can be tested using Postman or other API testing tools.

## Contribution Guidelines

Code contributions are welcome. Please follow the steps below:

1. Fork the project.
2. Create a new branch.
3. Commit your changes.
4. Create a Pull Request.

## License

This project uses the MIT License. For details, please refer to the LICENSE file in the project.