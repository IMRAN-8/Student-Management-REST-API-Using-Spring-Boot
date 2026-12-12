# Student Management REST API Using Spring Boot

**A simple REST API project for managing student information.**

---

## Project Summary

The Student Management REST API is developed using Java and Spring Boot. It provides basic operations for managing student records. Users can add a new student, view all students, search for a student by ID, update student details, and delete a student record. The API accepts and returns data in JSON format.


## Student Information

| Field | Details |
|---|---|
| **Name** | Md. Imran Hosen |
| **Student ID** | IT-24060 |
| **University** | Mawlana Bhashani Science and Technology University (MBSTU) |
| **Department** | Information and Communication Technology (ICT) |
| **Course Title** | Software Engineering Project Management |
| **Course Code** | ICT_3107 |

## Main Features

- Add a student with ID, name, email, department, and semester.
- View the complete list of students.
- Find a student using their ID.
- Update an existing student's information.
- Delete a student record by ID.
- Return suitable HTTP status codes for successful and unsuccessful requests.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web / Spring MVC | REST API development |
| Maven | Project and dependency management |
| Postman | API testing |
| HashMap | Temporary in-memory student storage |

**Note:** A database is not required for this assignment. Student records are stored in memory and are cleared when the application is restarted.

## Student Information Fields

| Field | Example |
|---|---|
| Student ID | `101` |
| Student Name | `Rahim Ahmed` |
| Email | `rahim@example.com` |
| Department | `CSE` |
| Semester | `3rd` |

## REST API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description | Success Response |
|---|---|---|---|
| **POST** | `/api/students` | Add a new student | `201 Created` |
| **GET** | `/api/students` | View all students | `200 OK` |
| **GET** | `/api/students/{id}` | Get a student by ID | `200 OK` |
| **PUT** | `/api/students/{id}` | Update a student's information | `200 OK` |
| **DELETE** | `/api/students/{id}` | Delete a student | `204 No Content` |

Other possible responses include `400 Bad Request` for missing required information, `404 Not Found` when a student ID does not exist, and `409 Conflict` when a new student uses an ID that already exists.

## Sample JSON Request

The following example shows the data format used to add a student:

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@example.com",
  "department": "CSE",
  "semester": "3rd"
}
```

## API Testing Screenshots

The screenshots below show the API testing evidence for this project. Keep the image files inside the folder named `Screenshot` in the project root, using the filenames `1.png`, `2.png`, `3.png`, and `4.png`.

### Screenshot 1

![API testing screenshot 1](Screenshort/1.png)

### Screenshot 2

![API testing screenshot 2](Screenshort/2.png)

### Screenshot 3

![API testing screenshot 3](Screenshort/3.png)

### Screenshot 4

![API testing screenshot 4](Screenshort/4.png)

## Project Deliverables

- Spring Boot project source code.
- REST API endpoints for the five required CRUD operations.
- Postman collection for API testing.
- Assignment report in DOCX format.
- API testing screenshots.

## Conclusion

This project provides a simple way to manage student records through a REST API. It covers the required CRUD operations and demonstrates the use of Java, Spring Boot, JSON requests, and HTTP response codes in a student management application.

---
