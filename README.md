🚀 Selenium Framework – With POM vs Without POM
📌 Project Overview

This automation project is developed using Selenium WebDriver with Java.
Framework follows Page Object Model (POM) design pattern for better structure and maintainability.

🔹 Without POM (Normal Approach)

In this approach:

Web elements and test logic are written in the same class.

Locators are directly used inside test methods.

Code becomes lengthy and difficult to maintain.

❌ Disadvantages:

Code duplication

Difficult maintenance

Low readability

Not suitable for large projects

🔹 With POM (Page Object Model)

In POM:

Each page has a separate class.

Web elements are declared as variables.

Actions are written as reusable methods.

Test class only calls page methods.

✅ Advantages:

Reusable Code

Easy Maintenance

Clean Structure

Better Readability

Industry Standard Approach

🛠️ Tech Stack

Java

Selenium WebDriver

TestNG

Maven

▶️ How to Run

Install Java & Maven

Clone Repository

Open in IDE

Run testng.xml
