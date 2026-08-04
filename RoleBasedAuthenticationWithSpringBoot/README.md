# Role Based Authentication With Spring Boot

This project demonstrates a simple Role-Based Authentication system using Spring Boot, Spring Security, Spring Data JPA, and MySQL.

## Features
- **User Authentication**: Securely validate user credentials against a database.
- **Role-Based Access**: Differentiate logic based on user roles (e.g., `user` vs `admin`).
- **REST API**: Exposes login endpoint at `/user/api/login`.

## Technologies Used
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL

## Setup & Configuration
Update your `src/main/resources/application.properties` to connect to your local MySQL database:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springrest
spring.datasource.username=root
spring.datasource.password=YourPassword
```

## API Endpoint: Login
- **URL**: `/user/api/login`
- **Method**: `GET`
- **Parameters**: 
  - `username`: User's username
  - `password`: User's password

### Expected Outputs

#### 1. Successful Authentication
When a user logs in successfully, they receive a customized greeting based on their role.

![Successful Authentication](images/api_success_response.png)

*Example JSON:*
```json
{
    "message": "Hello johnWelcome. your Role is User"
}
```

#### 2. Failed Authentication
When a user provides incorrect credentials or the user does not exist, they receive an appropriate error message.

![Failed Authentication](images/api_error_response.png)

*Example JSON (Invalid Password):*
```json
{
    "message": "Invalid username or password "
}
```
