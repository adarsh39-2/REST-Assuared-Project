# REST Assured API Automation Testing

A Java-based API automation testing project built using **Rest Assured**, **JUnit 5**, and **Maven**. This project tests the Restful Booker API and demonstrates common API automation concepts, from basic health checks to CRUD operations, authentication, JSON Schema validation, and data-driven testing.

## Tech Stack

- **Java 21** – Programming language
- **Maven** – Build and dependency management
- **Rest Assured 6.3.0** – API request creation and response validation
- **JUnit 5** – Test execution and assertions
- **JSON Schema Validator** – Validating response structure
- **Jackson Databind** – JSON serialization/deserialization support

## Features

- API health check using GET
- Create a booking using POST
- Retrieve all booking IDs
- Retrieve a booking by ID
- Update a booking using PUT
- Partially update a booking using PATCH
- Delete a booking using DELETE
- Generate authentication tokens
- Use authentication cookies for protected operations
- Validate response status codes and JSON fields
- Validate responses against JSON Schema
- Data-driven testing using JUnit `@ValueSource` and `@CsvSource`
- Reusable request specifications and test data methods
- Run selected test classes together using a JUnit test suite
- Generate test execution reports using Maven Surefire

## Project Structure

~~~text
Testing/
├── pom.xml
└── src/
    └── test/
        ├── java/
        │   ├── base/
        │   │   └── BaseTest.java
        │   ├── config/
        │   │   └── ApiConfig.java
        │   ├── models/
        │   │   └── Booking.java
        │   ├── tests/
        │   │   ├── ApiHealthTest.java
        │   │   ├── AuthenticationTest.java
        │   │   ├── BookingTest.java
        │   │   ├── DataDrivenTest.java
        │   │   ├── SchemaTest.java
        │   │   └── TestSuite.java
        │   └── utils/
        │       └── TestData.java
        └── resources/
            └── booking-schema.json
~~~

## Prerequisites

Make sure you have installed:

1. Java JDK 21
2. Apache Maven
3. Git

Check your installations:

~~~bash
java -version
mvn -version
git --version
~~~

## How to Run the Project

### 1. Clone the repository

~~~bash
git clone https://github.com/adarsh39-2/REST-Assuared-Project.git
~~~

### 2. Open the project

Open the cloned project folder in IntelliJ IDEA or your preferred Java IDE.

### 3. Run all tests

From the directory containing `pom.xml`, execute:

~~~bash
mvn clean test
~~~

### 4. Run a specific test class

~~~bash
mvn -Dtest=BookingTest test
~~~

Other examples:

~~~bash
mvn -Dtest=ApiHealthTest test
mvn -Dtest=AuthenticationTest test
mvn -Dtest=SchemaTest test
mvn -Dtest=DataDrivenTest test
~~~



## Test Reports

Maven Surefire generates test result files after execution:

~~~text
target/surefire-reports/
~~~

You can open the generated `.txt` or `.xml` files to review test execution results.

## API Under Test

The project currently uses the Restful Booker demo API:

~~~text
https://restful-booker.herokuapp.com
~~~

The base URL is configured in:

~~~text
src/test/java/config/ApiConfig.java
~~~

The API is an external demo service. Its availability and data may change, so test results can depend on the service's current state.

## Author

**Adarsh Kumar Gupta**

---

If you find this project useful, feel free to ⭐ the repository.
