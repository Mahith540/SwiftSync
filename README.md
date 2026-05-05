# SwiftSync: Scalable Real-Time Chat Engine

SwiftSync is a high-performance chat system designed to scale across multiple server nodes. It solves the classic "WebSocket Scaling" problem by using **Redis Pub/Sub** as a message broker between instances.

## 🚀 Key Features

*   **Real-Time Messaging**: Instant communication using **WebSockets (STOMP)**.
*   **Horizontal Scalability**: Messages are synchronized across multiple server instances via **Redis Pub/Sub**.
*   **Persistent Storage**: Chat history and user data managed with **PostgreSQL** and **Spring Data JPA**.
*   **Modern Java**: Built using **Java 21** for optimal performance.

## 🏗️ Architecture

When a user sends a message:
1.  The message hits a specific server instance via WebSocket.
2.  The server publishes that message to a **Redis Channel**.
3.  All other server instances (which are subscribed to that Redis Channel) receive the message.
4.  Each server pushes the message to its own locally connected WebSocket clients.

*This ensures that User A on Server 1 can talk to User B on Server 2 seamlessly.*

## 🛠️ Tech Stack

*   **Backend**: Spring Boot 3.2, WebSockets (STOMP)
*   **Messaging**: Redis Pub/Sub
*   **Database**: PostgreSQL
*   **Language**: Java 21
*   **Build Tool**: Maven

## 📈 "Resume-Ready" Highlights

*   **Solved Distributed State**: Implemented cross-server message synchronization using Redis, overcoming the inherent statefulness of WebSockets.
*   **Architected Multi-Module System**: Organized code into `core`, `auth`, and `api` modules for better maintainability and separation of concerns.
*   **Optimized Serialization**: Used custom Jackson configuration for seamless Java 8+ Date/Time serialization across the network.

## 🚦 Getting Started

### Prerequisites
*   Java 21+
*   Docker (for Redis & Postgres)

### Setup
```bash
cd SwiftSync
docker-compose up -d
mvn clean install
```

### Running the API
```bash
cd swiftsync-api
mvn spring-boot:run
```

---
*A showcase of distributed application engineering and real-time synchronization.*
