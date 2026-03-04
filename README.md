# Configuration Manager API

A Spring Boot demo project showcasing key concepts: Bean Scopes, Profiles, Conditional Properties, and AOP.

## 🎯 Concepts Covered

- **Bean Scopes:** Singleton vs Prototype
- **@Value:** Reading properties from `application.properties`
- **@Profile:** Environment-specific configurations (dev/prod)
- **@ConditionalOnProperty:** Feature toggles
- **AOP (Aspect-Oriented Programming):** Method logging

## 🚀 Features

- Configuration management with different profiles
- Feature toggle system (enable/disable email)
- Bean scope demonstration (Singleton vs Prototype)
- Automatic method logging using AOP

## 📋 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/config/info` | Get app configuration |
| GET | `/config/environment` | Get active profile info |
| POST | `/email/send` | Send email (if enabled) |
| GET | `/counter/test` | Test bean scopes |
| GET | `/health` | Health check |

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.x
- Spring AOP
- Maven

## ⚙️ How to Run

1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/spring-boot-configuration-manager.git
cd spring-boot-configuration-manager
```

2. Run the application
```bash
mvn spring-boot:run
```

3. Access the API at `http://localhost:8080`

## 🧪 Testing

**Test Bean Scopes:**
```bash
GET http://localhost:8080/counter/test
```

**Test Profiles (switch between dev/prod):**
Change in `application.properties`:
```properties
spring.profiles.active=dev  # or prod
```

**Test Feature Toggle:**
Enable/disable email in `application.properties`:
```properties
features.email.enabled=true  # or false
```

## 📚 What I Learned

- How Singleton vs Prototype scopes work in Spring
- Managing different configurations for dev/prod environments
- Using @Value to inject properties
- Implementing feature toggles with @ConditionalOnProperty
- Automatic logging with AOP aspects

## 👨‍💻 Author

[Your Name] - Learning Spring Boot