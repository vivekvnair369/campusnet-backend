# CampusNet Frontend-to-Backend API Mapping

This document provides a clear mapping between the existing React frontend features/actions and the new Spring Boot REST API endpoints.

---

## 1. Authentication Portal

### Register Account
- **Frontend Form**: Student Registration Modal / Onboarding
- **Action**: User submits name, email, password, role, college/dept details, and skills.
- **Backend Endpoint**: `/api/auth/register`
- **HTTP Method**: `POST`
- **Authentication Required**: `No`
- **Request Body (JSON)**:
  ```json
  {
    "name": "Rahul Verma",
    "email": "rahul.verma@kec.ac.in",
    "password": "password",
    "role": "student",
    "mobile": "+91 94411 55667",
    "studentId": "2023KEC045",
    "institution": "Kuppam Engineering College",
    "university": "KEC Kuppam",
    "department": "Computer Science & Engineering",
    "course": "B.Tech CSE",
    "year": "3rd Year",
    "state": "Andhra Pradesh",
    "city": "Kuppam",
    "skills": ["Java", "Spring Boot"]
  }
  ```
- **Response Body (JSON)**:
  ```json
  {
    "token": "eyJhbGciOi...",
    "user": {
      "id": "usr-student-e3892d8f",
      "name": "Rahul Verma",
      "email": "rahul.verma@kec.ac.in",
      "role": "student",
      "status": "active",
      "skills": ["Java", "Spring Boot"]
    }
  }
  ```

### Login
- **Frontend Form**: Auth Portal Modal (Email + Password)
- **Action**: User logs in to get access token.
- **Backend Endpoint**: `/api/auth/login`
- **HTTP Method**: `POST`
- **Authentication Required**: `No`
- **Request Body (JSON)**:
  ```json
  {
    "email": "rahul.verma@kec.ac.in",
    "password": "password"
  }
  ```
- **Response Body (JSON)**:
  ```json
  {
    "token": "eyJhbGciOi...",
    "user": {
      "id": "usr-student-e3892d8f",
      "name": "Rahul Verma",
      "email": "rahul.verma@kec.ac.in",
      "role": "student",
      "status": "active"
    }
  }
  ```

---

## 2. User & Profile Management

### Get Current User Profile
- **Frontend View**: AppContext loading session / Student Dashboard Header
- **Action**: Fetch current user session details.
- **Backend Endpoint**: `/api/users/me`
- **HTTP Method**: `GET`
- **Authentication Required**: `Yes (Bearer JWT)`
- **Response Body (JSON)**:
  ```json
  {
    "id": "usr-std-001",
    "name": "Aarav Sharma",
    "email": "aarav.sharma@nitk.edu.in",
    "mobile": "+91 98765 43210",
    "studentId": "2023CSB1042",
    "institution": "National Institute of Technology Karnataka (NITK)",
    "department": "Artificial Intelligence & Machine Learning",
    "role": "student",
    "skills": ["PyTorch", "Computer Vision", "ROS2"],
    "bio": "AI/ML undergraduate researching edge computer vision...",
    "github": "https://github.com/aarav-ai",
    "linkedin": "https://linkedin.com/in/aarav-sharma-ai",
    "interests": ["Precision Agriculture", "Edge Computing"]
  }
  ```

### Update Profile
- **Frontend Form**: Student Profile Edit Modal
- **Action**: User updates bio, links, department, state, skills.
- **Backend Endpoint**: `/api/users/me`
- **HTTP Method**: `PUT`
- **Authentication Required**: `Yes (Bearer JWT)`
- **Request Body (JSON)**:
  ```json
  {
    "bio": "Researching edge ML models for computer vision.",
    "github": "https://github.com/new-handle",
    "skills": ["PyTorch", "TensorRT", "FastAPI"],
    "interests": ["Edge Robotics"]
  }
  ```
- **Response Body (JSON)**: Same structure as Get Current User Profile with updated fields.

---

## 3. Team Formation & Workspace

### Create Team
- **Frontend Form**: Team Formation View (Create 6-Member Team Modal)
- **Action**: Leader fills Team Name, Project Name, and Domain.
- **Backend Endpoint**: `/api/teams`
- **HTTP Method**: `POST`
- **Authentication Required**: `Yes (Bearer JWT)`
- **Request Body (JSON)**:
  ```json
  {
    "name": "Team CyberMesh",
    "projectName": "IoT Swarm Security Protocols",
    "domain": "IoT & Network Security",
    "eventId": "ev-001"
  }
  ```
- **Response Body (JSON)**:
  ```json
  {
    "id": "team-cybermesh-uuid",
    "name": "Team CyberMesh",
    "projectId": "proj-uuid",
    "projectName": "IoT Swarm Security Protocols",
    "domain": "IoT & Network Security",
    "leaderId": "usr-std-001",
    "leaderName": "Aarav Sharma",
    "maxMembers": 6,
    "status": "forming",
    "eventId": "ev-001",
    "members": [
      {
        "userId": "usr-std-001",
        "name": "Aarav Sharma",
        "role": "Team Leader",
        "isLeader": true
      }
    ],
    "requiredRoles": [
      { "role": "Team Leader", "departmentHint": "Artificial Intelligence & Machine Learning", "filled": true, "filledBy": "Aarav Sharma" },
      { "role": "Technical Lead", "departmentHint": "CSE / IT", "filled": false },
      { "role": "Hardware Engineer", "departmentHint": "ECE / EEE", "filled": false }
    ]
  }
  ```

### Browse Teams / Search
- **Frontend Page**: Team Formation Hub cards
- **Action**: Retrieve teams matching optional filters (e.g. eventId, skill, status).
- **Backend Endpoint**: `/api/teams`
- **HTTP Method**: `GET`
- **Authentication Required**: `Yes (Bearer JWT)`
- **Query Params**: `eventId` (optional)
- **Response Body (JSON)**: Array of Team Response objects.

---

## 4. Join Request Flow

### Send Join Request
- **Frontend Action**: Click "Join Slot" button on Team card
- **Action**: Applicant applies to fill a specific role slot.
- **Backend Endpoint**: `/api/teams/{teamId}/join-requests`
- **HTTP Method**: `POST`
- **Authentication Required**: `Yes (Bearer JWT)`
- **Request Body (JSON)**:
  ```json
  {
    "message": "I would like to apply for the Technical Lead role slot.",
    "requestedRole": "Technical Lead",
    "requestedRoleIndex": 1,
    "requestedSkills": ["React", "TypeScript"]
  }
  ```
- **Response Body (JSON)**:
  ```json
  {
    "id": "req-98fa21",
    "teamId": "team-001",
    "applicantId": "usr-std-002",
    "applicantName": "Pooja Iyer",
    "message": "I would like to apply for the Technical Lead role slot.",
    "status": "PENDING",
    "requestedRole": "Technical Lead",
    "requestedRoleIndex": 1
  }
  ```

### Accept Request
- **Frontend Action**: Team Leader accepts request
- **Backend Endpoint**: `/api/join-requests/{requestId}/accept`
- **HTTP Method**: `POST`
- **Authentication Required**: `Yes (Bearer JWT, Leader Role verified internally)`
- **Response**: `200 OK` (Applicant is added as member; request status becomes ACCEPTED).

### Reject Request
- **Frontend Action**: Team Leader rejects request
- **Backend Endpoint**: `/api/join-requests/{requestId}/reject`
- **HTTP Method**: `POST`
- **Authentication Required**: `Yes (Bearer JWT, Leader Role verified internally)`
- **Response**: `200 OK` (Request status becomes REJECTED).

### Cancel Request
- **Frontend Action**: Applicant withdraws request
- **Backend Endpoint**: `/api/join-requests/{requestId}`
- **HTTP Method**: `DELETE`
- **Authentication Required**: `Yes (Bearer JWT, applicant verified internally)`
- **Response**: `204 NO CONTENT`.
