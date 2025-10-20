# Test Automation Framework

## Overview
This project automates a test scenario on [https://www.saucedemo.com/](https://www.saucedemo.com/) using Scala, Selenium, and Cucumber. It logs in with given credentials, selects the highest-priced item without sorting, and adds it to the cart.

## Technology Stack
- Scala 3.3.7
- sbt
- Selenium WebDriver 4.19.1
- Cucumber Scala 8.22.0
- Cucumber JUnit 7.14.0 (JUnit 4 runner)
- JUnit 4.13.2

## Requirements
- Java 11 or higher
- Chrome browser installed
- Compatible ChromeDriver installed and accessible in PATH

## How to Run
1. Ensure ChromeDriver path is set correctly (either in PATH or in DriverManager).
2. Run all tests with:
   ```bash
   sbt clean test
