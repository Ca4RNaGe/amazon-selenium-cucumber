# Amazon.in Selenium + Cucumber Automation Project

A clean, beginner-friendly **Selenium WebDriver + Cucumber BDD + TestNG** automation project for **Amazon India (`https://www.amazon.in`)**.

## Tech Stack
- **Java 21**
- **Selenium 4** (automatic ChromeDriver via Selenium Manager)
- **Cucumber 7** (BDD `.feature` files + Step Definitions)
- **TestNG** (Assertions & Test Runner)
- **Maven** (`mvnw.cmd`)

## Project Structure
```text
├── pom.xml
├── testng.xml
└── src
    ├── main/java/com/amazon/test/
    │   ├── pages/
    │   │   ├── HomePage.java
    │   │   ├── SearchResultsPage.java
    │   │   ├── ProductPage.java
    │   │   └── CartPage.java
    │   └── utils/
    │       └── DriverManager.java
    └── test/
        ├── java/com/amazon/test/
        │   ├── hooks/Hooks.java
        │   ├── runners/TestRunner.java
        │   └── stepdefs/AmazonSteps.java
        └── resources/features/
            ├── amazon_search.feature
            └── amazon_cart.feature
```

## How to Run
```bash
.\mvnw.cmd test
```

## Test Report
After execution, open:
`target/cucumber-report.html`
