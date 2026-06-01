# Docker to Kubernetes: Infrastructure Foundations

<div align="center">

![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![Kubernetes](https://img.shields.io/badge/kubernetes-%23326ce5.svg?style=for-the-badge&logo=kubernetes&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Nginx](https://img.shields.io/badge/nginx-%23009639.svg?style=for-the-badge&logo=nginx&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-%2300000f.svg?style=for-the-badge&logo=mysql&logoColor=white)

</div>

---

This repository showcases the evolution of a Spring Boot application's infrastructure, moving from a multi-container Docker Compose environment to a fully orchestrated Kubernetes cluster.

## 🎯 Project Goals
The objective of this project was to learn and implement industry-standard DevOps practices, including:
*   **Containerization:** Packaging applications with Docker.
*   **Orchestration:** Managing service lifecycles and scaling.
*   **Load Balancing:** Distributing traffic across multiple instances.
*   **Persistence:** Decoupling storage from compute nodes.
*   **Networking:** Implementing reverse proxies and Ingress controllers.

## 🏗️ Evolution Path

### [Phase 1: Docker Compose](./docker-compose-env/README.md)
A local orchestration setup using Docker Compose and Nginx.
*   **Focus:** Service dependencies, environment configuration, and basic load balancing.

### [Phase 2: Kubernetes](./kubernetes-env/README.md)
A more robust deployment using Minikube to simulate a multi-node cluster.
*   **Focus:** High availability, self-healing, and declarative infrastructure management.

---

## 🛠️ Application Overview
The core of this project is a **[Spring Boot REST API](./app/README.md)** that connects to a **MySQL** database. It includes endpoints for:
*   `GET /hello`: Returns the container's Hostname/IP (used for verifying load balancing).
*   `GET /health`: Validates the database connection.
*   `POST /addEntity`: Stores a message in MySQL.
*   `GET /getEntity`: Retrieves stored messages.

## 🚀 Getting Started
To explore the implementation, navigate to the respective documentation:
1.  [View Phase 1 Documentation (Docker Compose)](./docker-compose-env/README.md)
2.  [View Phase 2 Documentation (Kubernetes)](./kubernetes-env/README.md)

---
*Created as part of a DevOps learning journey.*
