# 🌍 Travel Destination Planner

## Overview

Travel Destination Planner is a full-stack web application that allows admins to manage travel destinations and users to explore and save destinations they want to visit.

---

## Implemented Features

### 1-  Admin Dashboard

* Admin login functionality
* Fetch destinations from external API (REST Countries)
* Add destinations to internal database
* Remove destinations from database

### 2- User Dashboard

* User login functionality
* View all approved destinations
* View destination details:

    * Country name
    * Capital
    * Region
    * Population
    * Currency
    * Flag image

### 3- Wishlist Feature (Backend Fully Implemented)

* Add destination to wishlist
* Remove destination from wishlist
* Prevent duplicate entries (handled in backend)
* Retrieve user wishlist via API

---

##  Tech Stack

### 1- Frontend

* Angular 21
* TypeScript
* HTML / CSS

### 2- Backend

* Spring Boot 3+
* Java 24
* REST APIs
* Postman for API testing

### 3- Database

* MySQL

---

##  API Endpoints

### Authentication

* `POST /auth/login`
* `POST /auth/register`

### Admin

* `POST /admin/destination` (provide json body with destination details)
* `GET /admin/destination/name/{countryName}`
* `DELETE /admin/destination/{id}`

### User

* `GET /user/destination` (provide json body with destination details)
* `GET /user/destination/{id}`
* `GET /user/destination/search/{keyword}`

### Wishlist

* `POST /user/wishlist/{userId}/{destinationId}`
* `GET /user/wishlist/{userId}`
* `DELETE /user/wishlist/{userId}/{destinationId}`


---

## How to Run the Project

### 🔹 Backend

1. Navigate to backend folder
2. Create your own configuration file:

```
src/main/resources/application.properties
```

Use this template:

```
spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Run the application:

```
mvn spring-boot:run

or from terminal 

.\mvnw.cmd spring-boot:run
 
 ```

Backend runs on:

```
http://localhost:8080
```

---

### 🔹 Frontend

1. Navigate to frontend folder

```
cd frontend
```

2. Install dependencies:

```
npm install
```

3. Run the app:

```
ng serve
```

Frontend runs on:

```
http://localhost:4200
```

---

## Seed Data

- you can register with any normal user data then login
- admin credentials: 
  - email: alihussien@gmail.com
  - password: hello@123

##  Notes
* Backend logic is fully functional and tested using API calls.
* Wishlist feature is implemented and validated on backend.
* Duplicate wishlist entries are prevented using backend validation.
* Frontend integration is partially completed and under refinement.
* Double-click on buttons is required to make them respond.


