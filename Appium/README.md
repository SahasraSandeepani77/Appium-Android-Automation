# Appium Android Mobile Automation Testing

## Project Overview

This project focuses on Android mobile application automation testing using Appium and Java.

The project was developed as a hands-on practice project to explore mobile automation testing using an Android Emulator.

It includes automation scenarios for an Android application, phone settings, SMS functionality, and screenshot capturing.

## Technologies Used

- Java
- Appium
- Selenium WebDriver
- TestNG
- Maven
- Android Studio Emulator
- UiAutomator2
- Android Debug Bridge (ADB)

## Project Structure

```text
Appium/
│
├── .mvn/
│
├── app/
│   └── ApiDemos.apk
│
├── src/
│   │
│   ├── main/
│   │   ├── java/
│   │   │   └── org/
│   │   │       └── example/
│   │   │           └── Main.java
│   │   │
│   │   └── resources/
│   │       └── screenshots/
│   │           └── Accessibility.png
│   │
│   └── test/
│       └── java/
│           ├── Take_Screenshorts.java
│           ├── Test_Appium_App.java
│           ├── Test_Phone_Setting.java
│           ├── Test_Phone_Sms.java
│           └── ChangeOrientation.java
│
├── target/
├── .gitignore
├── pom.xml
└── README.md

## Test Scenarios

1. Screenshot Capturing
- Capture screenshots during Android automation execution.
- Save screenshots for testing 
  
2. Android Application Automation
- Launch and interact with Android applications.
- Automate application navigation using Accessibility ID.
- Perform basic application interaction using Appium.
  
3. Phone Settings Automation
- Open Android phone settings.
- Automate Airplane Mode functionality.
- Verify settings changes using explicit waits and assertions.
  
4. SMS Automation
- Perform SMS-related automation scenarios.
- Send test SMS messages using Appium mobile commands.
  
5. Screen Orientation Automation
- Retrieve the current device screen orientation.
- Change screen orientation from Portrait to Landscape.
- Verify orientation changes using Appium.
  
6. Mobile Element Inspection
- Inspect Android UI elements using Appium Inspector.
- Identify element attributes and locators.
- Explore the UI hierarchy for element identification.
  
7. Version Control & Collaboration
- Manage project code using Git and GitHub.
- Perform commit and push operations.
- Maintain project updates through GitHub.
  
8. CI/CD – GitHub Actions
- Explore GitHub Actions workflow integration.
- Practice automating project workflows.

## Application Under Test

ApiDemos Android Application.

## Prerequisites

- Java JDK
- Android Studio
- Android Emulator
- Node.js and Appium Server
- Appium UiAutomator2 Driver
- Appium Inspector
- Maven

## Project Setup

1. Clone the repository.
2. Open the project in VS Code or IntelliJ IDEA.
3. Install the required Java and Maven dependencies.
4. Start the Android Emulator.
5. Start the Appium Server.
6. Configure the Appium desired capabilities.
7. Execute the automation test classes.

## Learning Objectives

- Understanding mobile application automation testing.
- Learning Appium with Java.
- Working with Android Emulator.
- Automating Android application functionalities.
- Understanding mobile automation capabilities.
- Capturing screenshots during test execution.

## Author

QA Automation Testing | Mobile Application Automation

## Project Status

Hands-on learning project. Additional automation scenarios and improvements will be added.
