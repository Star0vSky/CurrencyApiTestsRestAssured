# Currency API Test Automation (Rest Assured)

This project is an API test automation framework built with Rest Assured and a layered architecture.

**Project Type:** API Test Automation  
**Tested API:** apilayer Currency Data API (https://api.apilayer.com)

## Project Description

This project contains automated API tests for validating currency exchange endpoints, including live and historical rates.
The tests cover both positive and negative scenarios, ensuring correctness of responses, error handling, and API stability.

**Goal:** to verify correctness of currency data responses and API error handling under different input conditions.

### The project includes tests for:
- Live currency rates endpoint validation
- Historical currency rates validation
- Invalid API key scenarios
- Missing API key scenarios
- Invalid endpoint handling
- Invalid request parameters (currency/source/date)

## Project Structure

```Bash

CurrencyApiTests/
├─ src/
│  ├─ main/
│  │  └─ java/
│  │     ├─ api/
│  │     │   └─ CurrencyApi.java        - API request layer (Rest Assured wrappers)
│  │     │
│  │     └─ config/
│  │         └─ Consts.java             - API configuration (base URL, endpoints, keys)
│  │
│  └─ test/
│     └─ java/
│        ├─ base/
│        │   └─ BaseTest.java           - Base setup (RequestSpecification)
│        │
│        ├─ data/
│        │   └─ TestData.java          - Test input data (params, dates, cases)
│        │
│        └─ tests/
│           ├─ live/
│           │   └─ LiveCurrencyTests.java
│           ├─ historical/
│           │   └─ HistoricalCurrencyTests.java
│           └─ error/
│               └─ ErrorHandlingTests.java
└─ pom.xml
```
## Technology Stack
- Java 17+
- Maven
- Rest Assured
- JUnit 5
- Hamcrest Matchers

## Installation and Running

**1.** Clone repository:
```Bash
git clone https://github.com/Star0vSky/CurrencyApiTestsRestAssured
cd CurrencyApiTests
```
**2.** Install dependencies:
```Bash
mvn clean install
```
**3.** Run all tests:
```Bash
mvn test
```
**4.** Run specific test class:
```Bash
mvn test -Dtest=LiveCurrencyTests
```

## API Test Coverage

### Live Currency Tests
- Valid live rate requests
- Missing API key scenario
- Invalid API key scenario
- Invalid currency/source validation

### Historical Currency Tests
- Valid historical date requests
- Old date with no available data
- Invalid date format handling
- Missing date parameter validation

### Error Handling Tests
- Invalid endpoint response validation (404)

## API Client Layer

The CurrencyApi class acts as a wrapper over Rest Assured and provides reusable methods for:
- Live currency endpoint requests
- Historical currency endpoint requests
- Negative test scenarios (invalid key, invalid endpoint)

## Test Data Layer

All test inputs are centralized in TestData:
- Valid / invalid currencies
- Sources (USD, invalid sources)
- Historical dates (valid, invalid, empty)
- Parameter combinations for edge cases

## Configuration Layer

All API configuration is stored in:
```text
config.Consts
```
Includes:
- Base URL
- Endpoint paths
- API keys (valid/invalid)
- JSON response paths for assertions

## Main Test Scenarios

### 1. Live Endpoint Tests
- Validate successful response structure
- Validate currency rates values
- Validate error handling for invalid input

### 2. Historical Endpoint Tests
- Validate correct historical rates
- Validate error responses for invalid/old/missing date

### 3. Error Handling Tests
- Validate 404 response for invalid endpoint

## Possible Improvements
- Add Allure reporting
- Add CI pipeline (GitHub Actions)
- Replace static Consts with .properties config
- Add POJO models for response deserialization
- Add logging layer (Request/Response logging)

## Author
API automation framework project built for portfolio purposes.