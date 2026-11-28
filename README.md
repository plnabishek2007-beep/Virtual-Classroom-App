# Virtual Classroom Application

Data Alcott Systems internship task **JV-ED-004** / student code **DAS-JV-ED-004**.

## Overview

A full-stack Spring Boot virtual classroom application with authentication, role-based dashboards, classroom enrollment, assignments, submissions and grading, attendance, real-time STOMP chat, whiteboard tools, materials, recordings, polls, notifications, analytics, and a browser camera/screen-share live-class demo.

## Technology

- Java 17
- Spring Boot 3.4
- Spring MVC, Security 6, Data JPA, Validation
- Thymeleaf
- WebSocket / STOMP
- H2 for local development; MySQL for deployment
- Maven
- HTML5, CSS3, JavaScript, Chart.js
- JUnit 5 and MockMvc

## Quick start on Windows

1. Install Java 17 or newer.
2. Run `start.bat`, or execute:
   ```bat
   mvn spring-boot:run
   ```
3. Open http://localhost:8080

The default local database is a file-based H2 database at `./data/virtualclass`. No MySQL setup is required for the demo.

## Demo credentials

These accounts are created and used with BCrypt passwords during startup.

| Role | Email | Password |
|---|---|---|
| Admin | admin@virtualclass.test | Admin123! |
| Teacher | teacher@virtualclass.test | Teacher123! |
| Student | student@virtualclass.test | Student123! |

## MySQL configuration

Create the database using `database-setup.sql`, then configure environment variables:

```bat
set DB_URL=jdbc:mysql://localhost:3306/virtual_class_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
set DB_DRIVER=com.mysql.cj.jdbc.Driver
mvn spring-boot:run
```

Safe configuration examples are in `.env.example`. Never commit real database passwords.

## Main routes

- `/login`
- `/register`
- `/dashboard`
- `/classrooms`
- `/live`
- `/chat`
- `/whiteboard`
- `/assignments`
- `/attendance`
- `/materials`
- `/recordings`
- `/polls`
- `/calendar`
- `/analytics`
- `/notifications`
- `/profile`

REST health endpoint: `GET /api/health`

## Testing

```bat
mvn test
```

## Live chat and video

Chat uses an actual STOMP endpoint at `/ws` and persists messages in the selected classroom. The live page uses the browser WebRTC-compatible camera, microphone, and screen sharing APIs. A single local participant preview is fully usable. Multi-party remote peer routing and TURN infrastructure are not included and should be configured for production.

## File uploads

Uploaded files are stored below `./uploads`, outside source-controlled folders. Assignment and material uploads validate the HTTP upload and generate server-generated safe filenames.

## Screenshots

Run the application and capture the login, dashboards, classroom, live, chat, whiteboard, assignments, attendance, and analytics pages locally.

## Known limitations

- H2 is the default local database; MySQL is supported through environment variables.
- Video conferencing is a local browser demo, not a TURN-backed production service.
- Recording module supports database metadata and local uploaded playback URLs.
- Whiteboard supports local drawing/export tools; database synchronization and persistence hooks are prepared for future classroom collaboration expansion.

## Repository and task

- GitHub: https://github.com/plnabishek2007-beep/Virtual-Classroom-App
- Internship task: https://www.freeinternships.in/java-full-stack-internship/java-full-stack-internship-free-virtual-classroom-app-jv-ed-004.php
