# Temperature Converter - E2E Automation Framework

A robust Behavior-Driven Development (BDD) automation framework designed to validate the functional accuracy and UI constraints of a Temperature Converter web application. This project ensures precise conversions across Celsius, Fahrenheit, and Kelvin scales, including complex city-specific thermal offsets.

## 🚀 Tech Stack
**QA & Automation:** Java 21, Selenium WebDriver 4.21, Cucumber BDD, TestNG, Maven, Jenkins, and GitHub.

## 📋 Project Scope & Strategy
*   **Methodology:** BDD (Behavior Driven Development) using Gherkin for business-readable test scenarios.
*   **Design Pattern:** Page Object Model (POM) with PageFactory for enhanced maintainability.
*   **Data-Driven Testing:** Utilized Cucumber Scenario Outlines to validate thermal offsets for 10 Indian cities.
*   **Execution:** Automated browser setup and teardown using WebDriverManager in global Hooks.

## 📂 Project Structure
*   `src/test/java`: Page Objects, Step Definitions, and Hooks.
*   `src/test/resources`: Gherkin Feature files (TemperatureConverter.feature).
*   `documentation/`: Contains RTM (Requirement Traceability Matrix), Test Cases (TC_011 - TC_100), and Defect Reports.
*   `pom.xml`: Maven configuration and dependency management.

## 🛠️ Key Test Scenarios Covered
1.  **Input Validations:** Handled empty fields, non-numeric characters, and scientific notation (Bug D_01).
2.  **Boundary Value Analysis:** Validated Absolute Zero (-273.15°C) and Upper Boundary (1000 units).
3.  **Core Conversion Logic:** Verified mathematical accuracy for C ↔ F ↔ K conversions.
4.  **City Offsets:** Validated relative temperature mappings for cities including Chennai, Mumbai, and Delhi.

## 🐛 Defect Tracking & Reporting
Identified and logged **5 critical defects**, including:
*   **D_02:** System rejection of decimal inputs (Severity: Critical).
*   **D_03:** Incorrect boundary validation for Absolute Zero (Severity: High).
*   **D_04:** Incorrect degree symbol notation for Kelvin scale (Severity: Low).


