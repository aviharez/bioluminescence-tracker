# Bioluminescence Tracker API
### Lumina Kayak Tours - Night Excursion Glow Intensity Logger

A lightweight RESTful API built with **Spring Boot** and an **H2 in-memory database** that lets tour guides record and query bioluminescent sighting data across three lagoon routes.

---

## Prerequisites

| Tool | Version                                    |
|------|--------------------------------------------|
| Java JDK | 17 or higher                               |
| Maven | 3.8+ (or use the bundled `mvnm` wrapper    |
| IntelliJ IDEA | Any recent version (Community or Ultimate) |

---

## Running the Application

### Option 1: IntelliJ IDEA

1. Open IntelliJ IDEA → **File > Open** → select the `bioluminescence-tracker` folder.
2. Wait for Maven to download dependencies.
3. Open `src/main/java/com/project/bioluminescencetracker/BioluminescenceTrackerApplication.java`.
4. Click the green **Run** icon next to `main()`.
5. The API starts on `http://localhost:8080`.

### Option 2: Terminal (Maven Wrapper)

```bash
# From the project root directory
./mvnm spring-boot:run
```

On Windows:
```bash
mvnm.cmd spring-boot:run
```

### Option 3: Build % Run JAR

```bash
./mvnm clean package -DskipTests
java -jar target/bioluminescence-tracker-0.0.1.jar
```

---

## H2 Console (Database Inspector)

While the app is running, visit:

```
http://localhost:8080/h2-console
```

Use these credentials:
- JDBC URL: `jdbc:h2:mem:trackerdb`
- Username: `sa`
- Password: *(leave blank)*

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/sightings` | Create a new sighting |
| GET | `/api/sightings` | Get all sightings (newest first) |
| GET | `/api/sightings/route/{routeName}` | Get sightings filtered by route |

### Valid Route Names
- `The Mangroves`
- `Heron Cove`
- `Starfish Point`

### Intensity Scale
Integer from `1` (faint glow) to `5` (peak bloom).

---

## Sample curl Commands

### Create a sighting
```bash
curl -X POST http://localhost:8080/api/sightings \
  -H "Content-Type: application/json" \
  -d '{
    "routeName": "The Mangroves",
    "intensity": 4,
    "timestamp": "2026-04-17T07:00:00",
    "guideName": "Marco Reyes"
  }'
```

### Create a sighting (timestamp auto-set to now)
```bash
curl -X POST http://localhost:8080/api/sightings \
  -H "Content-Type: application/json"
  -d '{
    "routeName": "Heron Cove",
    "intensity": 5,
    "guideName": "Sara Kim"
  }'
```

### Get all sightings
```bash
curl http://localhost:8080/api/sightings
```

### Get sightings by route
```bash
curl "http://localhost:8080/api/sightings/route/The%20Mangroves"
curl "http://localhost:8080/api/sightings/route/Heron%20Cove"
curl "http://localhost:8080/api/sightings/route/Starfish%20Point"
```

--- 

## Sample JSON Request Body

```json
{
  "routeName": "Starfish Point",
  "intensity": 4,
  "timestamp": "2026-04-17T07:00:00",
  "guideName": "Lena Torres"
}
```

## Sample JSON Response
```json
{
    "guideName": "Lena Torres",
    "intensity": 4,
    "routeName": "Starfish Point",
    "sightingId": "206a9e33-0ea7-4c35-8bb7-7bcc6154b0bf",
    "timestamp": "2026-04-17T07:00:00"
}
```

## Validation Error Response
```json
{
    "detail": {
        "intensity": "Intensity must be at most 5"
    },
    "error": "Validation Failed",
    "timestamp": "2026-04-17T07:45:04.951905300",
    "status": 400
}
```

---