# REST Assured API Automation Framework

## Project Overview
This project is a Java-based API Automation Testing Framework developed using REST Assured and TestNG. It automates REST API testing, validates HTTP status codes and response data, and generates HTML execution reports using Extent Reports.

## Tech Stack
- Java 17
- REST Assured 5.5.1
- TestNG 7.10.2
- Maven
- Extent Reports 5.1.2
- IntelliJ IDEA
- JSONPlaceholder REST API

## Features
- Automated testing of GET, POST, PUT, PATCH and DELETE requests.
- Positive and negative API test scenarios.
- Reusable base test configuration.
- Common request specification using RequestSpecUtils.
- Reusable response validation using ResponseValidator.
- Test execution through a TestNG XML suite.
- HTML test execution reports using Extent Reports.
- Maven-based dependency management.

## Test Scenarios

| Test Class | Scenario | Expected Status |
|---|---|---|
| GetApiTest | Retrieve a post | 200 |
| PostApiTest | Create a post | 201 |
| PutApiTest | Update a complete post | 200 |
| PatchApiTest | Partially update a post | 200 |
| DeleteApiTest | Delete a post | 200 |
| NegativeApiTest | Retrieve an invalid post ID | 404 |

## Project Structure

```text
RestAssured_API_Automation_Framework
│
├── src
│   └── test
│       └── java
│           └── com.example
│               ├── base
│               │   └── BaseTest.java
│               ├── tests
│               │   ├── GetApiTest.java
│               │   ├── PostApiTest.java
│               │   ├── PutApiTest.java
│               │   ├── PatchApiTest.java
│               │   ├── DeleteApiTest.java
│               │   └── NegativeApiTest.java
│               └── utils
│                   ├── RequestSpecUtils.java
│                   ├── ResponseValidator.java
│                   ├── ExtentReportManager.java
│                   └── ExtentTestListener.java
│
├── testng.xml
├── pom.xml
└── .gitignore
```

## How to Run the Tests

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 17 and Maven are configured.
4. Allow Maven to download the project dependencies.
5. Open `testng.xml`.
6. Right-click and select Run.

## Test Execution Report

Extent Reports generates an HTML report at:

`test-output/ExtentReport.html`

Open this file in a browser to view test names and execution results.

## Test Results

- Total automated test scenarios: 6
- Test execution: Successful
- Passed: 6
- Failed: 0

## API Under Test

JSONPlaceholder: https://jsonplaceholder.typicode.com

**Note:** JSONPlaceholder is a fake REST API for testing and prototyping. POST, PUT, PATCH and DELETE requests return simulated responses and do not permanently modify server data.

## Author
Deval Patil

Java | REST Assured | TestNG | API Automation Testing