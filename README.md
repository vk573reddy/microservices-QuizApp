# Microservices QuizApp

A **Spring Boot microservices-based Quiz Application** demonstrating modular service design, service discovery, and inter-service communication.

---

## 🧩 Modules

This repository is organized into independent microservices:

* **service-registry** – Eureka service discovery server
* **question-service** – Handles CRUD operations for quiz questions
* **quiz-service** – Aggregates questions into quizzes and evaluates answers

---

## 🚀 Features

* Service registration & discovery with **Eureka**
* RESTful APIs for managing questions and quizzes
* Inter-service communication between `quiz-service` and `question-service`
* Modular architecture for scalability and maintainability

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Cloud (Eureka, Feign/RestTemplate)
* Maven
* H2 / SQL Database (configurable)

---

## ⚙️ Setup & Running

1. **Clone the repository**

   ```bash
   git clone https://github.com/vk573reddy/microservices-QuizApp.git
   cd microservices-QuizApp
   ```

2. **Run Service Registry**

   ```bash
   cd service-registry
   mvn spring-boot:run
   ```

3. **Run Question Service**

   ```bash
   cd ../question-service
   mvn spring-boot:run
   ```

4. **Run Quiz Service**

   ```bash
   cd ../quiz-service
   mvn spring-boot:run
   ```

5. **Access Eureka Dashboard**
   Visit [http://localhost:8761](http://localhost:8761) to confirm services are registered.

---

## 📡 Example Endpoints

* **Question Service**

  * `GET /questions` – Get all questions
  * `POST /questions` – Add new question
  * `GET /questions/{id}` – Get question by ID

* **Quiz Service**

  * `POST /quiz/create?category={category}&numQ={n}` – Create a quiz
  * `POST /quiz/submit/{quizId}` – Submit answers and evaluate

---

## 🧪 Testing

* Use **Postman** or **curl** to interact with services.
* Example:

  ```bash
  curl -X POST http://localhost:8081/questions \
  -H "Content-Type: application/json" \
  -d '{"text": "What is Spring Boot?", "options": ["Framework", "Database"], "answer": "Framework"}'
  ```

---

## 📂 Directory Structure

```
microservices-QuizApp/
├── question-service/
├── quiz-service/
└── service-registry/
```

---

## ✅ Notes

* Start **service-registry** before other services.
* Ensure ports are correctly set in each service’s `application.properties`.
* Extend the project with API Gateway, security (JWT), or containerization (Docker) for production use.

---

## 📜 License

This project is open source. Add your preferred license (MIT, Apache, etc.).
