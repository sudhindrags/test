## IFM Project Management Tool

### This project contains:

- **Backend** - Spring Boot (Java 17, Maven)
- **Frontend** - React (Served through nginx)
- **Database** - H2 in-memory database (No installation needed)

Both are fully containerized using **Docker Compose**

### Prerequisites (Install These Locally)

1. Docker

    ```bash
    Download & install from:
    https://www.docker.com/products/docker-desktop/

    To verify:
    docker --version
    ```

2. Docker Compose

    ```bash
    Included automatically in Docker Desktop.

    Verify:
    docker compose version

    (No other dependencies (Node, Maven, Java) are needed locally since Docker will handle everything.)
    ```

### How to Build and Run the Project

1. Build containers & start the stack

    From the project root:
    ```bash
    docker compose up --build
    ```

    This will:
    - Build the Spring Boot app (backend)
    - Build the React frontend
    - Create two containers: backend and frontend
    - Start them automatically

### Service URLs

- Backend (Spring Boot)
    - http://localhost:8080/api/**
    - http://localhost:8080/swagger-ui/index.html

- Frontend (React + Nginx)
    - http://localhost:3000

- H2 Database Console
    - http://localhost:8080/h2-console
        ```bash
        JDBC URL → jdbc:h2:mem:ifmpmt
        Username → sa
        Password → password
        ```
        **NOTE**: _When running in Docker, the H2 console is still bound to localhost inside the container, so your host cannot reach it._
