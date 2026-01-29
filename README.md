# Java-backend

### installation:

Have JDK installed.

Install and run Mysql.

run `./mvnw spring-boot:run`.

### swagger url:

http://localhost:3001/swagger-ui/index.html

### project structure:
```
java/com/openclassrooms/p3
├── configs
│   ├── ApplicationConfiguration.java
│   ├── JwtAuthenticationFilter.java
│   ├── OpenApiConfig.java
│   ├── SecurityConfiguration.java
│   └── StaticConfig.java
├── controllers
│   ├── AuthController.java
│   ├── MessageController.java
│   ├── RentalController.java
│   └── UserController.java
├── dtos
│   ├── AuthLoginDto.java
│   ├── AuthRegisterDto.java
│   ├── MessageRequestDto.java
│   ├── RentalDto.java
│   ├── RentalUpdateRequestDto.java
│   ├── responses
│   │   ├── AuthResponseDto.java
│   │   ├── MessageResponseDto.java
│   │   ├── RentalAllResponseDto.java
│   │   └── RentalRs.java
│   └── UserDto.java
├── entities
│   ├── Message.java
│   ├── Rental.java
│   └── User.java
├── exceptions
│   └── GlobalExceptionHandler.java
├── P3Application.java
├── repositories
│   ├── MessageRepository.java
│   ├── RentalRepository.java
│   └── UserRepository.java
└── services
    ├── AuthenticationService.java
    ├── ImageService.java
    ├── JwtService.java
    ├── MessageService.java
    └── RentalService.java
resources
├── application.properties
├── images
└── logback-spring.xml
```
