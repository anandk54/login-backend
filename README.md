# Login Backend

A Helidon MicroProfile backend service.

## Project Structure

```
src/main/java/com/login/backend/
├── controller/          # REST API endpoints
│   ├── GreetController.java
│   └── SimpleGreetController.java
├── service/             # Business logic
│   └── GreetingService.java
├── model/               # Data transfer objects
│   └── Message.java
└── package-info.java

src/main/resources/
├── META-INF/
│   ├── beans.xml
│   ├── microprofile-config.properties
│   └── native-image/
└── logging.properties

src/test/java/com/login/backend/
└── controller/
    └── GreetControllerTest.java
```

## Build and Run

```bash
# Build the project
mvn package

# Run the application
java -jar target/login-backend.jar
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/greet` | Get default greeting |
| GET | `/greet/{name}` | Get personalized greeting |
| PUT | `/greet/greeting` | Update greeting message |
| GET | `/simple-greet` | Simple greeting with metrics |
| GET | `/simple-greet/{name}` | Personalized greeting with metrics |
| GET | `/health` | Health check endpoint |

## Configuration

Application configuration is in `src/main/resources/META-INF/microprofile-config.properties`:

- `server.port` - Server port (default: 8080)
- `server.host` - Server host (default: 0.0.0.0)
- `app.greeting` - Default greeting message
