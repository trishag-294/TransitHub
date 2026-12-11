# Database and entity relationships

Database: `rentflow` (MySQL 8, utf8mb4). Hibernate creates/updates tables from entities on first run.

| Table | Main fields | Relationships / constraints |
|---|---|---|
| `users` | user_id, full_name, email, password, role | Email unique; one user can create many bookings. Password contains a BCrypt hash. |
| `vehicles` | vehicle_id, vehicle_type, vehicle_name, registration_number, brand, model, per_minute_rate, vehicle_status, description | Registration number unique. Single-table inheritance stores Car/Bike/ElectricScooter rows in this table. |
| `bookings` | booking_id, customer_user_id, vehicle_vehicle_id, start_time, expected_return_time, actual_return_time, applied_rate, billable_minutes, final_amount, status | Many bookings belong to a user and vehicle. Booking stores rate snapshot. Status is indexed. |
| `payments` | payment_id, booking_booking_id, method, status, amount, paid_at | One-to-one booking relation; booking FK unique prevents duplicate payment rows. |
| `maintenance_records` | maintenance_id, vehicle_vehicle_id, description, service_date, completion_date | Many maintenance records can refer to one vehicle. |

## Primary and foreign keys

- Each entity has an auto-generated numeric primary key.
- `bookings.customer_id` (generated from the `customer` relation) references `users`.
- `bookings.vehicle_id` references `vehicles`.
- `payments.booking_id` references `bookings` and is unique.
- `maintenance_records.vehicle_id` references `vehicles`.
- `users.email` and `vehicles.registration_number` are unique.

Exact generated foreign-key column names are Hibernate naming-strategy output. Use Workbench's schema inspector after first startup to inspect the exact names for the chosen Hibernate version.

## Import order

1. Execute `database/create_database.sql`.
2. Start the Spring Boot application; Hibernate creates the tables.
3. Optionally execute `database/insert_sample_data.sql`. The startup initializer already inserts the sample vehicles if the vehicle table is empty.
