<div align="center">

# 🚀 Selenium Parallel Test Automation Framework

### ⚡ Scalable • Thread-Safe • Multi-Browser • Reporting Enabled

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-brightgreen?style=for-the-badge)
![TestNG](https://img.shields.io/badge/TestNG-Framework-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-blue?style=for-the-badge)
![Extent Reports](https://img.shields.io/badge/Extent-Reports-purple?style=for-the-badge)

A robust and maintainable Selenium Automation Framework built using **Java**, **Selenium WebDriver**, **TestNG**, and **Extent Reports** with support for **Parallel Execution**, **Headless Testing**, and **Thread-Safe Driver Management**.

</div>

---

# ✨ Features

✅ Parallel Test Execution  
✅ Multi-Browser Support  
✅ Thread-Safe WebDriver Management  
✅ Extent HTML Reporting  
✅ Screenshot Capture on Failure  
✅ Headless Browser Execution  
✅ Page Object Model (POM)  
✅ Centralized Configuration Management  
✅ Reusable Utilities & Components  
✅ Explicit Wait Implementation  
✅ Data-Driven Testing with TestNG  

---

# 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| ☕ Java | Programming Language |
| 🌐 Selenium WebDriver | Browser Automation |
| 🧪 TestNG | Test Execution Framework |
| 📦 Maven | Dependency Management |
| 📊 Extent Reports | HTML Reporting |
| 🔧 WebDriverManager | Driver Management |

---

# 🏗️ Framework Architecture

```text
src
 ├── main
 │   ├── java
 │   │   ├── base
 │   │   ├── config
 │   │   ├── driver
 │   │   ├── enums
 │   │   ├── exceptions
 │   │   ├── listeners
 │   │   ├── pages
 │   │   ├── reports
 │   │   └── utils
 │   │
 │   └── resources
 │       └── config.properties
 │
 └── test
     └── java
         └── tests
```

---

# ⚙️ Framework Highlights

## 🔹 Parallel Execution

- Uses `ThreadLocal<WebDriver>`
- Supports parallel execution using TestNG
- Safe execution across multiple threads

```java
private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
```

---

## 🔹 Multi-Browser Support

Supported Browsers:

- 🌍 Chrome
- 🦊 Firefox
- 🔷 Edge

```java
CHROME
FIREFOX
EDGE
```

---

## 🔹 Headless Execution

Run tests in headless mode for CI/CD environments.

```properties
headless=true
```

---

# 📁 Configuration Management

All framework configurations are maintained inside:

```text
config.properties
```

### Example Configuration

```properties
base.url=https://demo.nopcommerce.com
browser=chrome
headless=false
pageLoadTimeout=60
screenshot.dir=screenshots
```

---

# 🚗 Driver Management

## 📌 DriverFactory

Responsible for:

- WebDriver initialization
- Driver lifecycle management
- Timeout configuration
- Thread-safe execution

### Key Features

```java
ThreadLocal<WebDriver>
```

✔️ Prevents driver collision during parallel execution.

---

# 🌐 BrowserManager

Handles:

- Browser initialization
- Browser-specific options
- Headless configuration
- WebDriverManager setup

### Supported Drivers

```java
ChromeDriver
FirefoxDriver
EdgeDriver
```

---

# 📄 Reporting System

## 📊 Extent Reports Integration

Framework includes rich HTML reporting using Extent Reports.

### Components

| Component | Responsibility |
|---|---|
| `ExtentManager` | Report initialization |
| `ExtentLogger` | Logging wrapper |
| `ExtentTestManager` | Thread-safe test handling |

---

## 📸 Screenshot Capture

Screenshots are automatically captured on failures.

### Screenshot Path

```text
screenshots/<TestClass>/<TestName>_<timestamp>.png
```

---

# 🧩 Design Patterns Used

| Pattern | Usage |
|---|---|
| 🏭 Factory Pattern | Driver creation |
| 📄 Page Object Model | Page structure |
| 🔒 Singleton Pattern | ExtentManager |
| 🧵 ThreadLocal Pattern | Driver/Test management |

---

# 📚 BasePage Utilities

The `BasePage` class provides reusable Selenium actions:

✔️ Click Operations  
✔️ Text Input  
✔️ Explicit Waits  
✔️ Visibility Checks  
✔️ Navigation Utilities  
✔️ Element Synchronization  

### Uses

```java
WebDriverWait
ExpectedConditions
```

---

# 🧪 Sample Test Flow

## ✅ Registration Test

Included sample automation flow:

### Test Steps

1. Open Registration Page
2. Select Gender
3. Fill Registration Form
4. Submit Form
5. Validate Success Message

---

## 🔄 Data-Driven Testing

Uses TestNG DataProvider with parallel execution.

```java
@DataProvider(parallel = true)
```

---

# 🚀 Running Tests

## ▶️ Run All Tests

```bash
mvn clean test
```

---

## ▶️ Run Specific Browser

```bash
mvn test -Dbrowser=firefox
```

---

## ▶️ Run Headless

```bash
mvn test -Dheadless=true
```

---

# ⚡ Parallel Execution Setup

## Example `testng.xml`

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Parallel Suite" parallel="tests" thread-count="3">

    <listeners>
        <listener class-name="com.amalw.listeners.ExtentTestListener"/>
    </listeners>

    <test name="Chrome Tests">
        <parameter name="browser" value="chrome"/>
        <classes>
            <class name="com.amalw.tests.RegistrationTest"/>
        </classes>
    </test>

    <test name="Firefox Tests">
        <parameter name="browser" value="firefox"/>
        <classes>
            <class name="com.amalw.tests.RegistrationTest"/>
        </classes>
    </test>

</suite>
```

---

# 📝 Logging Levels

Framework supports categorized logging:

```text
INFO
ACTION
VALIDATION
CONFIG
DRIVER
PASS
FAIL
ERROR
```

---

# 🧠 Exception Handling

## ⚠️ FrameworkException

Custom runtime exception used for:

- Invalid browser values
- Missing configuration values
- Driver initialization issues
- Framework-level failures

---

# 📌 Key Framework Components

| Component | Responsibility |
|---|---|
| ⚙️ ConfigManager | Reads configurations |
| 🌐 BrowserManager | Browser creation |
| 🚗 DriverFactory | Driver management |
| 📄 BasePage | Reusable Selenium methods |
| 🧪 RegisterPage | Page Object |
| 📸 ScreenshotManager | Screenshot capture |
| 📊 ExtentLogger | Logging |
| 📈 ExtentManager | Report setup |
| 🎧 ExtentTestListener | TestNG listener |

---

# ✅ Best Practices Implemented

✔️ Clean Code Principles  
✔️ Explicit Wait Strategy  
✔️ Thread-Safe Architecture  
✔️ Reusable Utilities  
✔️ Centralized Configuration  
✔️ Proper Exception Handling  
✔️ Separation of Concerns  
✔️ Maintainable Project Structure  

---

# 🔮 Future Enhancements

🚀 Selenium Grid Integration  
🚀 Docker Support  
🚀 Jenkins CI/CD Pipeline  
🚀 Retry Analyzer  
🚀 Allure Reports  
🚀 API Testing Integration  
🚀 Database Validation  
🚀 Cloud Execution Support  

---

# 📊 Report Location

Generated HTML Report:

```text
reports/index.html
```

Open the report in your browser after execution.

---

<div align="center">

# 👨‍💻 Author

## Amal

### ⭐ If you like this project, give it a star on GitHub!

</div>
