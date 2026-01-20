<div align="center">

# 🚀 Spring Boot Microservices Project

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.0-green)
![Maven](https://img.shields.io/badge/Maven-Build-orange)
![Status](https://img.shields.io/badge/Status-Active-success)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

</div>

---

## 📌 Project Overview
This project is built using **Java** and **Spring Boot**, with **Eureka Server** for service discovery and **Spring Cloud API Gateway** for routing.

It contains two microservices:
- **User Service** → Manages user-related data
- **Contact Service** → Manages contact information linked to users

When a request is made to the **User Service**, it internally communicates with the **Contact Service** through the **Spring Cloud API Gateway**, demonstrating microservice interaction and centralized routing.

---

## 📬 Postman Collection
- Import `postman/MicroserviceProject.postman_collection.json` into Postman to test all APIs.
- Includes sample requests for User and Contact services routed via API Gateway.

---

## 🛠️ Tech Stack
- ⚡ **Eureka** (Service Discovery)
- 🌐 **Spring Cloud API Gateway** (Routing)
- ☕ **Java 17**
- 🚀 **Spring Boot**
- 📦 **Maven**
- 🧪 **Postman** (API Testing)

---

## 🏗️ Architecture
```mermaid
graph TD
    A[Client] --> B[API Gateway]
    B --> C[Eureka Server]
    B --> D[User Service]
    B --> E[Contact Service]
    D --> E

## 🔌 Ports
| Service                  | Port  |
|---------------------------|-------|
| Eureka Server             | 8083  |
| Spring Cloud API Gateway  | 8084  |
| User Client Service       | 8082  |
| Contact Client Service    | 8081  |
"# MicroserviceProject" 
