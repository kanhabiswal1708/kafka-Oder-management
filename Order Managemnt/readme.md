Generate a complete, Dockerized Spring Boot microservices project called "Order Management System" with **three modules**: product-service, order-service, and notification-service. No database should be used; all data is stored in memory.

1. **Project Structure**
order-management-system/
├── product-service/
│   ├── src/main/java/... (Java code)
│   ├── application.yml
│   └── Dockerfile
├── order-service/
│   ├── src/main/java/... (Java code)
│   ├── application.yml
│   └── Dockerfile
└── notification-service/
    ├── src/main/java/... (Java code)
    ├── application.yml
    └── Dockerfile

Include a **docker-compose.yml** in the root folder to start:
- Zookeeper
- Kafka
- product-service
- order-service
- notification-service

---

2. **Tech Stack**
- Java 17+
- Spring Boot 3+
- Maven
- Spring Web
- Spring Kafka
- Lombok (@Data, @AllArgsConstructor, @NoArgsConstructor)
- Docker & Docker Compose
- Spring Sleuth for distributed tracing (optional)

---

3. **product-service**
- Model: Product { id:String, name:String, quantity:int, price:double }
- Store products in memory using a Map
- REST APIs:
  - GET /products/{id} → returns product details
  - PUT /products/{id} → updates product quantity
- application.yml: server.port=8081, Kafka bootstrap server pointing to Docker Kafka

---

4. **order-service**
- Model: Order { orderId:String, productId:String, quantity:int, totalPrice:double }
- DTO: OrderEvent { orderId, productId, quantity, totalPrice }
- Store orders in memory using a List<Order>
- REST APIs:
  - POST /orders → place order (calls product-service REST API to check availability)
  - GET /orders → get all orders
- Publishes OrderEvent to Kafka topic "order-events"
- application.yml: server.port=8082, Kafka bootstrap server pointing to Docker Kafka

---

5. **notification-service**
- Listens to Kafka topic "order-events"
- Prints order events to console (simulate notifications)
- application.yml: server.port=8083, Kafka bootstrap server pointing to Docker Kafka

---

6. **Docker Requirements**
- Each service has its own Dockerfile
- docker-compose.yml starts all services with proper ports and Kafka/Zookeeper
- Docker network allows inter-service communication
- Ports mapped: 8081, 8082, 8083 for services; 2181 for Zookeeper, 9092 for Kafka

---

7. **Additional Requirements**
- Include full code: models, DTOs, controllers, services, configurations
- Ensure Lombok annotations are correct to avoid missing getters/setters
- Exception handling for invalid requests or insufficient stock
- Code should compile and run perfectly in Docker without database
- Include Spring Sleuth for tracing across services
