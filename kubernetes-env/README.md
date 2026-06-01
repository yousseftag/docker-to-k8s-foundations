# Phase 2: Kubernetes Orchestration with Minikube

This phase transitions the architecture to a **simulated multi-node Kubernetes cluster** using **Minikube**, demonstrating self-healing, advanced scaling, and decoupled storage.

## 🚀 Key Concepts
*   **Minikube:** Multi-node cluster simulation (1 Master + Workers).
*   **Deployments & Pods:** Managed application lifecycle and self-healing.
*   **Services:** Stable internal IP and load balancing.
*   **PV & PVC:** Decoupled, persistent storage for MySQL.
*   **Ingress:** Native HTTP routing via `myapp.local`.

## 🏗️ Architecture

```text
[ External Client ]
        │
        ▼ (http://myapp.local)
[ Kubernetes Ingress ]
        │
        ▼
[ Service: myapp-service ]
        │
        ├─────────┬─────────┐
        ▼         ▼         ▼
    [ Pod ]   [ Pod ]   [ Pod ] (Spring Boot)
        │         │         │
        └─────────┼─────────┘
                  ▼
         [ Service: mysql-service ]
                  │
                  ▼
             [ Pod: MySQL ]
                  │
                  ▼
    [ Persistent Volume (PV/PVC) ]
```

## 🛠️ Setup & Execution

### Prerequisites
* Minikube
* kubectl

### Commands

1.  **Start Minikube Cluster:**
    ```bash
    minikube start --driver docker --nodes=2 --memory=3g --cpus=2
    ```

2.  **Enable Ingress Addon:**
    ```bash
    minikube addons enable ingress
    ```

3.  **Apply Manifests:**
    ```bash
    kubectl apply -f 01-storage-pv-pvc.yaml
    kubectl apply -f 02-mysql-deployment.yaml
    kubectl apply -f 03-springboot-deployment.yaml
    kubectl apply -f 04-ingress.yaml
    ```

4.  **Configure Local DNS:**
    Add the Minikube IP to your `/etc/hosts`:
    ```text
    <minikube-ip> myapp.local
    ```
    *(Get IP via `minikube ip`)*

## 🧪 Testing

*   **Hello Endpoint:** `curl http://myapp.local/hello`
*   **Database Check:** `curl http://myapp.local/health`
*   **Data Persistence:** Test write/read as in Phase 1, then restart the MySQL pod to see data persist.
