# gucci-ui-automation

UI test automation project for [Automation Exercise](https://automationexercise.com) - a practice e-commerce website.

## 🛠 Tech Stack

| Tool | Purpose |
|------|---------|
| Java 17 | Programming language |
| Selenide | UI browser automation |
| JUnit 5 | Test framework |
| Allure | Test reporting |
| Docker + Selenium Grid | Remote browser execution |
| Lombok | Boilerplate reduction |
| Owner | Configuration management |
| Datafaker | Test data generation |

## 📋 Test Coverage

- User Registration & Login
- Product Search
- Product Details
- Cart Management
- Place Order
- Contact Us Form
- Subscription Verification
- Test Cases Page

## 🚀 How to Run

### Local
```bash
./gradlew test
```

### Remote (Docker)
```bash
docker-compose up -d
./gradlew test
```

### Allure Report
```bash
./gradlew allureServe
```

## ⚙️ Configuration

Edit `src/main/resources/app.properties`:
```properties
remote=false
headless=false
dockerUrl=http://localhost:4444/wd/hub
```
