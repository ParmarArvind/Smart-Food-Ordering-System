# Smart Food Ordering System

A simple food ordering application built using **Java and Spring Boot**. This project focuses on understanding the core concepts of Spring, especially Dependency Injection, Inversion of Control (IoC), and bean management.

## About the Project

The Smart Food Ordering System demonstrates how Spring manages different food services and connects them without creating objects manually.

The application has two food services:
- **Veg Food Service** – provides vegetarian food details.
- **Non-Veg Food Service** – provides non-vegetarian food details.

A recommendation service uses Spring's Dependency Injection to get a food service and provide a recommendation. The REST controller exposes different endpoints to access these services.

## Technologies Used

- Java
- Spring Boot
- Spring Core
- Spring Dependency Injection
- Maven
- REST API

## Concepts Covered

While building this project, I worked with the following Spring concepts:

- **IoC (Inversion of Control):** Spring manages the creation and lifecycle of objects.
- **Dependency Injection:** Dependencies are provided by Spring instead of creating them manually.
- **`@Component`:** Registers classes as Spring-managed beans.
- **`@Autowired`:** Used for automatic dependency injection where required.
- **`@Primary`:** Defines the default bean when multiple implementations are available.
- **`@Qualifier`:** Helps select a specific bean when multiple implementations exist.
- **`@Lazy`:** Delays bean initialization until it is needed.
- **`@ComponentScan`:** Tells Spring which packages to scan for components.
- **`@RestController` and `@GetMapping`:** Used to create REST endpoints.

## Project Structure

```text
com.example.food
│
├── controller
│   └── FoodController.java
│
├── service
│   ├── FoodService.java
│   ├── VegFoodService.java
│   ├── NonVegFoodService.java
│   └── FoodRecommendationService.java
│
└── SmartFoodOrderingApplication.java
```

## API Endpoints

After starting the application, you can test these endpoints in your browser or using Postman.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/food/default` | Returns the default food details |
| GET | `/food/veg` | Returns vegetarian food details |
| GET | `/food/nonveg` | Returns non-vegetarian food details |
| GET | `/food/recommendation` | Returns a food recommendation |

**Base URL:** `http://localhost:8080`

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/ParmarArvind/Smart-Food-Ordering-System.git
   ```

2. Open the project in IntelliJ IDEA or your preferred Java IDE.

3. Make sure Java and Maven are installed.

4. Run the `SmartFoodOrderingApplication.java` file.

5. Open your browser or Postman and test the API endpoints listed above.

## What I Learned

This project helped me understand how Spring Boot handles dependencies and manages beans internally. I also got practical experience working with multiple implementations of an interface and selecting the required implementation using `@Qualifier` and `@Primary`.

It was a good starting point for learning how Spring applications are structured and how different components work together.

---

**Author:** Arvind Parmar

**GitHub:** [ParmarArvind](https://github.com/ParmarArvind)
