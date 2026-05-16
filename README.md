# docker-to-k8s-foundations

This project is a hands-on infrastructure foundations project built around one Spring Boot application. The current stage focuses on running the app with Docker Compose, Nginx load balancing, environment-based configuration, and persistent MySQL storage.

Kubernetes and Minikube will be added later as a separate next step. For now, this repository is intentionally focused on the Docker Compose version.

## Architecture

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

The Docker Compose environment contains three services:

- `nginx`: reverse proxy and load balancer exposed on the host.
- `api`: Spring Boot application, scalable with multiple replicas.
- `mysql`: database container with a persistent Docker volume.

## Project Structure

```text
.
├── app/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
├── docker-compose-env/
│   ├── .env.example
│   ├── .env.api.example
│   ├── .env.mysql.example
│   ├── docker-compose.yml
│   └── nginx/
│       └── nginx.conf
├── README1.md
├── README2.md
└── README.md
```

`README1.md` and `README2.md` are temporary context notes while the project evolves.

## Run with Docker Compose

From the Compose environment folder, create local env files from the examples:

```bash
cd docker-compose-env
cp .env.example .env
cp .env.api.example .env.api
cp .env.mysql.example .env.mysql
```

Build and start the environment with three API replicas:

```bash
docker compose up --build --scale api=3 -d
```

Stop the environment:

```bash
docker compose down
```

Stop the environment and delete the MySQL volume:

```bash
docker compose down -v
```

## Test the App

Check load balancing across API replicas:

```bash
for i in {1..6}; do curl http://localhost:8080/hello; echo ""; done
```

Check the database connection:

```bash
curl http://localhost:8080/health
```

Write a message to MySQL:

```bash
curl -X POST "http://localhost:8080/addEntity?text=FirstCommit"
```

Read messages from MySQL:

```bash
curl http://localhost:8080/getEntity
```

View Nginx routing logs:

```bash
docker compose logs nginx
```

## Local App Build

The Spring Boot app can be tested directly from the `app/` folder:

```bash
cd app
./mvnw test
```

## Next Step

The next stage will add a Kubernetes/Minikube environment under `kubernetes-env/` to practice Deployments, Services, persistent storage, and Ingress using the same application.
