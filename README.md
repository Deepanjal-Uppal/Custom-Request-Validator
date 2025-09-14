# Customer Request Validator

A Spring Boot-based Java application that validates customer input data using annotations. This project demonstrates how to enforce data integrity and format constraints using Java Bean Validation (JSR-380) with Hibernate Validator.

## 🧾 Features

Validates customer details including:

- Full Name  
- Mobile Number (10 digits)  
- Email ID (valid format)  
- Date of Birth (YYYY-MM-DD format)

Other highlights:

- Uses annotations like `@NotBlank`, `@Email`, `@Pattern`, and `@NotNull`  
- Implements entity class with validation logic  
- Easily extendable for REST API integration

## 🛠️ Technologies Used

- Java 17+  
- Spring Boot  
- Hibernate Validator (JSR-380)  
- Maven
