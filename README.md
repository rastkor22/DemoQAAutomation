# DemoQA Selenium Automation Framework

This project is a simple UI automation framework built using Java, Selenium WebDriver, TestNG, Maven, and WebDriverManager.  
It follows the Page Object Model (POM) design pattern.

---

## 🚀 Tech Stack

- Java 21
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager

---

## 📌 Application Under Test

https://demoqa.com

Pages automated:
- Login Page
- Text Box Page
- Check Box Page

---

## 🏗️ Project Structure

- src
    - main
        - java
            - com.rastkoristovic.demoqa
                - pages
                - utils
                - constants

    - test
        - java
            - tests

        - resources
            - config.properties

---

## ⚙️ Framework Features

- Page Object Model (POM)
- WebDriverFactory (Chrome + Firefox support)
- WebDriverManager (auto driver setup)
- Explicit Waits (WaitUtils)
- Config-driven framework
- TestNG test execution
- Clean separation of test and page logic

---

## ▶️ How to Run Tests

### Option 1: Maven

mvn test

### Option 2: TestNG XML
Run `testng.xml` directly from IntelliJ IDEA

---

## 🔧 Configuration

All configuration is stored in:

src/test/resources/config.properties

Example:

browser=chrome

baseUrl=https://demoqa.com

implicitWait=10

explicitWait=15

---

## 📊 Test Coverage

- Login functionality (negative test)
- Text Box form submission
- Check Box selection

---

## 📌 Design Pattern

This framework uses:

- Page Object Model (POM)
- Factory Pattern (DriverFactory)
- Utility classes (WaitUtils, ConfigReader)

---

## 👨‍💻 Author

Rastko Ristovic