# Project architecture

RentFlow is a single Spring Boot application (a monolith).

```mermaid
flowchart TD
 Browser[Browser: HTML CSS JavaScript] --> MVC[Spring MVC Controllers]
 MVC --> Service[Business Services]
 Service --> Repo[Spring Data JPA Repositories]
 Repo --> Hibernate[Hibernate ORM]
 Hibernate --> DB[(MySQL 8)]
 Security[Spring Security + BCrypt] -. protects .-> MVC
 Scheduler[Overdue Scheduler] --> Service
```

## Layers

- **Frontend:** Thymeleaf HTML templates, CSS and small vanilla JavaScript search behavior.
- **Controller:** maps browser requests and delegates work.
- **Service:** rental, billing, payment and maintenance business rules.
- **Repository:** Spring Data JPA interfaces; Hibernate generates SQL.
- **Model:** entities and the `Vehicle` inheritance hierarchy.
- **Configuration:** security, seed data and application startup settings.

## Rental request flow

1. Customer signs in; Spring Security loads the stored BCrypt hash.
2. Browser posts vehicle ID and expected return time.
3. `RentalController` obtains the authenticated customer through `CurrentUserService`.
4. `VehicleRentalService` starts a transaction and locks the vehicle row with `PESSIMISTIC_WRITE`.
5. If status is not AVAILABLE, the service rejects the request. Otherwise it marks the vehicle RENTED and saves a booking with server start time and rate snapshot.
6. Return uses the server clock, calculates billable minutes and final amount, completes the booking and makes the vehicle AVAILABLE.
7. Payment service creates one simulated payment record for the completed booking.

## ER diagram

```mermaid
erDiagram
 USERS ||--o{ BOOKINGS : creates
 VEHICLES ||--o{ BOOKINGS : rented_in
 BOOKINGS ||--o| PAYMENTS : has
 VEHICLES ||--o{ MAINTENANCE_RECORDS : serviced_by
 USERS { bigint user_id PK string email UK string password string role }
 VEHICLES { bigint vehicle_id PK string registration_number UK decimal per_minute_rate string vehicle_status }
 BOOKINGS { bigint booking_id PK bigint customer_user_id FK bigint vehicle_vehicle_id FK datetime start_time decimal applied_rate }
 PAYMENTS { bigint payment_id PK bigint booking_booking_id FK decimal amount string status }
 MAINTENANCE_RECORDS { bigint maintenance_id PK bigint vehicle_vehicle_id FK date service_date date completion_date }
```

## Billing

The booking stores `appliedRate` at the moment of rental. Later rate changes affect future rentals only. The server calculates the bill from actual timestamps using Java `Duration`; partial minutes round up. Money uses `BigDecimal`.

## Concurrency

The rental start transaction obtains a pessimistic write lock on the vehicle row before checking status. A second transaction must wait and then sees RENTED after the first commits. This is database-level coordination, not merely a Java `synchronized` block.
