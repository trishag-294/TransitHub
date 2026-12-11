# RentFlow Project Report

## Abstract
RentFlow is a web-based vehicle rental and fleet management mini-project. It demonstrates a Java/Spring application connected to MySQL and provides customer registration, vehicle discovery, minute-based rental, return, simulated payment and basic administration.

## Introduction
Short-duration urban travel often requires a convenient way to access a vehicle without owning one. RentFlow models a rental workflow in which customers choose a vehicle and are charged for actual usage in whole billable minutes.

## Problem statement
A simple rental workflow needs to track vehicle availability, customer bookings, rental duration, charges and maintenance. Manual tracking can cause inconsistent availability and unclear billing.

## Existing system
A manual or spreadsheet-based process can require staff to calculate rental duration and update availability themselves. This project uses a central database and server-side business rules instead.

## Proposed system
RentFlow provides a browser interface, secured Spring MVC endpoints, service-layer business logic and persistent MySQL entities. Rental charges use the saved per-minute rate and server timestamps.

## Objectives
- Build a beginner-friendly Java full-stack project.
- Demonstrate OOP and Java time/collection concepts.
- Persist customers, vehicles, bookings, payments and maintenance.
- Protect customer/admin access.
- Prevent concurrent rental starts for the same vehicle.
- Calculate transparent per-minute bills.

## Requirements
JDK 17, VS Code, Java Extension Pack, MySQL 8, MySQL Workbench and Maven (or generated Maven Wrapper). Browser required.

## Architecture
The project uses a monolithic layered architecture: Thymeleaf frontend → Spring MVC controller → service → Spring Data JPA repository → Hibernate → MySQL. Spring Security protects authenticated routes.

## Modules
1. Account registration and login.
2. Vehicle listing and filtering.
3. Rental initiation and return.
4. Billing calculation.
5. Overdue marking.
6. Simulated payment.
7. Admin rate and maintenance operations.

## Implementation
Vehicle inheritance is modeled with a JPA single-table hierarchy. Booking start is transactional and locks the vehicle row. Billing uses `Duration` and `BigDecimal`. Passwords are encoded with BCrypt. A scheduled task marks rentals overdue.

## Testing
Unit tests cover billable-minute rounding, minimum one-minute billing, amount calculation and invalid time order. Integration, UI, authorization and concurrent transaction tests remain to be added and executed in a configured MySQL/Maven environment.

## Conclusion
RentFlow demonstrates a realistic end-to-end rental workflow and important Java/Spring concepts in a compact educational application.

## Future enhancements
Complete admin CRUD and customer management, live timer display, downloadable invoice/receipt, real payment gateway (only with proper compliance), reporting dashboard, integration tests, audit logging, stronger validation and deployment hardening.
