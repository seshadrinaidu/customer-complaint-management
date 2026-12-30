# 🎧 Customer Complaint Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&duration=3000&pause=1000&color=14B8A6&center=true&vCenter=true&width=800&lines=CUSTOMER+COMPLAINT+MANAGEMENT;Organize.+Manage.+Resolve.;A+Java+Spring+Boot+REST+API" alt="Animated Customer Complaint Management heading" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/API-REST-2563EB?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Operations-CRUD-0D9488?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Port-8431-334155?style=for-the-badge" />
</p>

## 📌 Project Overview

**Customer Complaint Management REST API** is a backend application developed using Java and Spring Boot to manage customer complaint records through RESTful web services.

The application provides endpoints to create complaints, retrieve complaint records, update existing complaints, and delete complaints using their unique IDs.

It follows a controller-service architecture, separating HTTP request handling from service-level operations.

## ✨ Implemented Features

- 📝 Create a new customer complaint.
- 📋 Retrieve all complaint records.
- 🔍 Retrieve a complaint using its ID.
- ✏️ Update an existing complaint.
- 🗑️ Delete a complaint using its ID.
- 🔗 RESTful API endpoints using HTTP methods.
- 🧩 Controller and service layer separation.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Maven | Build and dependency management |

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A["API Client / Postman"] -->|"HTTP Request"| B["ComplaintController"]
    B -->|"Service Method Call"| C["CustomerComplaintService"]
    C -->|"Complaint Data / Result"| B
    B -->|"HTTP Response"| A

    style A fill:#CCFBF1,stroke:#0D9488,color:#134E4A
    style B fill:#99F6E4,stroke:#0F766E,color:#134E4A
    style C fill:#BFDBFE,stroke:#2563EB,color:#1E3A8A
```

## 🌐 API Documentation

**Base URL**

```text
http://localhost:8431/complaints
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/complaints` | Create a new complaint |
| GET | `/complaints` | Retrieve all complaints |
| GET | `/complaints/getComplaintsById/{id}` | Retrieve a complaint by ID |
| PUT | `/complaints/updateComplaintById/{id}` | Update a complaint by ID |
| DELETE | `/complaints/deleteComplaintById/{id}` | Delete a complaint by ID |

### 📩 Sample API Requests

**1. Create Complaint**

```http
POST /complaints
Content-Type: application/json
```

Provide a JSON request body matching the fields defined in `CustomerEntity`.

**2. Get All Complaints**

```http
GET /complaints
```

**3. Get Complaint by ID**

```http
GET /complaints/getComplaintsById/1
```

**4. Update Complaint**

```http
PUT /complaints/updateComplaintById/1
Content-Type: application/json
```

Provide the updated complaint details in the request body.

**5. Delete Complaint**

```http
DELETE /complaints/deleteComplaintById/1
```

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Maven
- IntelliJ IDEA or another Java IDE
- Postman for API testing

### Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/customer-complaint-management.git
```

### Navigate to the Project

```bash
cd customer-complaint-management
```

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The controller documents the API base URL as:

```text
http://localhost:8431
```

Ensure the application configuration and required dependencies are set up before running the application.

## 🧪 API Testing

Use **Postman** to test the available endpoints:

- Create a customer complaint.
- Retrieve all complaints.
- Retrieve a complaint by ID.
- Update complaint details.
- Delete a complaint by ID.

## 🚀 Future Enhancements

- Complaint status tracking.
- Complaint priority classification.
- Customer and support-agent management.
- Complaint assignment and resolution workflows.
- Input validation and centralized exception handling.
- Authentication and role-based authorization.
- API documentation using Swagger / OpenAPI.

*These are proposed enhancements, not claims about currently implemented functionality.*

## 👨‍💻 Developer

**Seshadri Naidu**  
Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <b>Building dependable backend solutions, one REST API at a time. 🚀</b>
</p>
