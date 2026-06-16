# Healthcare Patient Management System

## Overview

This is a Healthcare Patient Management System built using Spring Boot and PostgreSQL. The application provides secure REST APIs for managing patients, doctors, and appointments. JWT authentication is implemented to secure access to healthcare data.

## Features

* Patient Management
* Doctor Management
* Appointment Scheduling
* JWT Authentication
* Role-Based Access
* FHIR-style Patient Response
* PostgreSQL Database Integration
* Docker Support

## Tech Stack

* Java 17
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* PostgreSQL
* Maven
* Docker

## API Endpoints

### Authentication

POST /api/auth/login

### Patients

GET /api/patients

POST /api/patients

### Doctors

GET /api/doctors

POST /api/doctors

### Appointments

GET /api/appointments

POST /api/appointments

## Project Architecture

Controller → Service → Repository → PostgreSQL

## Security

* JWT Token Authentication
* Protected REST APIs
* Role-based Authorization

## Docker

Build Application:

mvn clean package

Run Docker:

docker compose up --build

## Future Enhancements

* Prescription Management
* Medical Records Module
* Audit Logging for HIPAA Compliance
* AWS Deployment
* Unit Testing with JUnit and Mockito

## Author

Raja Shekar
Java Full Stack Developer
