# Commerce App - Full Stack Setup Guide

This project combines a Spring Boot backend with a React frontend.

## Prerequisites

- Java 26 or higher
- Node.js 16 or higher
- npm or yarn
- PostgreSQL (for database)
- MongoDB (configured in compose.yaml)

## Project Structure

```
commerceApp/
├── src/
│   ├── main/java/com/commerceTool/app/
│   │   ├── controller/          # REST API controllers
│   │   ├── service/             # Business logic
│   │   ├── repository/          # Data access layer
│   │   ├── model/               # Domain entities
│   │   ├── config/              # Spring configuration
│   │   └── util/                # Utility classes
│   └── resources/
│       ├── static/              # Served React build files
│       └── templates/
├── frontend/                    # React application
│   ├── src/
│   │   ├── components/          # Reusable components
│   │   ├── pages/               # Page components
│   │   ├── api/                 # API client
│   │   ├── utils/               # Utilities
│   │   └── App.js
│   └── public/
├── build.gradle.kts
└── compose.yaml
```

## Getting Started

### Backend Setup

1. Install dependencies and build:
   ```bash
   ./gradlew build
   ```

2. Start the services:
   ```bash
   docker compose up
   ```

3. The backend API will be available at `http://localhost:8080`

### Frontend Setup (Development)

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Create `.env` file:
   ```bash
   cp .env.example .env
   ```

4. Start the development server:
   ```bash
   npm start
   ```

5. The frontend will open at `http://localhost:3000`

## Development Workflow

### Running Backend in Development

```bash
./gradlew bootRun
```

### Running Frontend in Development

```bash
cd frontend
npm start
```

**Note**: The React dev server will proxy API requests to the backend running on port 8080.

## Production Build

Build the entire application (backend + frontend):

```bash
./gradlew build
```

This will:
1. Install frontend dependencies
2. Build the React application
3. Copy built React files to `src/main/resources/static/`
4. Build the Spring Boot JAR with embedded React assets

Run the production build:
```bash
./gradlew bootRun -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

Or run the JAR:
```bash
java -jar build/libs/commerceApp-0.0.1-SNAPSHOT.jar
```

## Available Tasks

### Gradle Commands

- `./gradlew build` - Build entire project
- `./gradlew bootRun` - Run Spring Boot application
- `./gradlew clean` - Clean build files
- `./gradlew npmInstall` - Install frontend dependencies
- `./gradlew npmBuild` - Build React frontend
- `./gradlew copyFrontendBuild` - Copy React build to static resources

### npm Commands (from `frontend/`)

- `npm start` - Start development server
- `npm run build` - Build for production
- `npm test` - Run tests
- `npm run eject` - Eject from React Scripts (irreversible)

## API Integration

The frontend uses `src/api/apiClient.js` to communicate with the backend. Configure the API URL in `frontend/.env`:

```
REACT_APP_API_URL=http://localhost:8080/api
```

For production, the frontend will automatically use relative paths since both are served from the same domain.

## Database Setup

The project uses PostgreSQL and MongoDB (via Docker Compose). Configuration:

```yaml
# compose.yaml
services:
  postgres:
    # PostgreSQL config
  mongodb:
    # MongoDB config
```

Start services:
```bash
docker compose up
```

## Troubleshooting

### Frontend build fails
- Ensure Node.js is installed: `node -v`
- Clear npm cache: `npm cache clean --force`
- Delete `frontend/node_modules` and reinstall: `npm install`

### CORS issues
- Ensure backend is running on `http://localhost:8080`
- Check `REACT_APP_API_URL` in `frontend/.env`

### Port conflicts
- Backend: port 8080
- Frontend dev server: port 3000
- Change ports if needed in respective configurations

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://react.dev)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
