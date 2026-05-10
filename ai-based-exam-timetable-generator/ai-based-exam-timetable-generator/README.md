# AI-Based Exam Timetable Generator

A directly runnable Spring Boot + MySQL project for IntelliJ IDEA.

## Requirements
- Java 17
- Maven 3.9+
- MySQL 8+
- IntelliJ IDEA

## Database Setup
1. Open MySQL Workbench.
2. Ensure username/password in `src/main/resources/application.properties` are correct.
3. Default config uses:
   - Database: `exam_timetable_db`
   - Username: `root`
   - Password: `root`
4. The database is created automatically if it does not exist.

## Run in IntelliJ
1. Open IntelliJ IDEA.
2. Select **Open** and choose this project folder.
3. Wait for Maven dependencies to download.
4. Update MySQL username/password in `application.properties` if needed.
5. Run `ExamTimetableGeneratorApplication`.
6. Open `http://localhost:8080`

## Features
- Add subjects
- Add rooms
- Generate clash-free timetable
- Clear timetable
- View data in browser

## API Endpoints
- `GET /api/subjects`
- `POST /api/subjects`
- `DELETE /api/subjects/{id}`
- `GET /api/rooms`
- `POST /api/rooms`
- `DELETE /api/rooms/{id}`
- `GET /api/timetable`
- `POST /api/timetable/generate`
- `DELETE /api/timetable`

## Notes
- Scheduling avoids same class clash in same slot.
- Scheduling avoids same room clash in same slot.
- Room allocation checks capacity.
- Weekends are skipped during schedule generation.
