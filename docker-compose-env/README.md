# Phase 1: Docker Compose Orchestration

This sub-project demonstrates a modern, containerized backend architecture using **Docker Compose**. It focuses on load balancing, dynamic routing, and persistent storage.

## 🏗️ Architecture

The system consists of three layers in an isolated Docker network:

1.  **Nginx (Load Balancer - Port 8080):** Reverse proxy distributing traffic across API instances.
2.  **Spring Boot (API Replicas - Port 8081):** Scalable business logic layer (scaled to 3 instances).
3.  **MySQL (Database - Port 3306):** Persistent data storage with healthcheck integration.

```text
[ Client ]
    |
    v
[ Nginx :8080 ]
    |
    v
[ Spring Boot API replicas :8081 ]
    |
    v
[ MySQL + Docker volume ]
```

## 🚀 Setup & Execution

### Prerequisites
* Docker & Docker Compose
* `curl`

### Commands

1.  **Prepare Environment:**
    ```bash
    cp .env.example .env
    cp .env.api.example .env.api
    cp .env.mysql.example .env.mysql
    ```

2.  **Start Cluster:**
    ```bash
    docker compose up --build --scale api=3 -d
    ```

3.  **Stop Cluster:**
    ```bash
    docker compose down
    ```

## 🧪 Testing

*   **Load Balancing:** `for i in {1..6}; do curl http://localhost:8080/hello; echo ""; done`
*   **Database Health:** `curl http://localhost:8080/health`
*   **Write Data:** `curl -X POST "http://localhost:8080/addEntity?text=DockerTest"`
*   **Read Data:** `curl http://localhost:8080/getEntity`
