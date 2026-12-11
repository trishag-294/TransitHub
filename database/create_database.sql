CREATE DATABASE IF NOT EXISTS rentflow CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE rentflow;

-- Tables are also mapped by the JPA entities. These CREATE TABLE statements
-- let you prepare the full schema directly in MySQL Workbench before startup.
CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT NOT NULL AUTO_INCREMENT,
  full_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(32) NOT NULL,
  PRIMARY KEY (user_id),
  UNIQUE KEY uk_users_email (email)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vehicles (
  vehicle_id BIGINT NOT NULL AUTO_INCREMENT,
  vehicle_type VARCHAR(40) NOT NULL,
  vehicle_name VARCHAR(255),
  registration_number VARCHAR(255) NOT NULL,
  brand VARCHAR(255),
  model VARCHAR(255),
  per_minute_rate DECIMAL(10,2) NOT NULL,
  vehicle_status VARCHAR(40),
  description VARCHAR(1000),
  PRIMARY KEY (vehicle_id),
  UNIQUE KEY uk_vehicles_registration (registration_number)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bookings (
  booking_id BIGINT NOT NULL AUTO_INCREMENT,
  customer_user_id BIGINT NOT NULL,
  vehicle_vehicle_id BIGINT NOT NULL,
  start_time DATETIME(6) NOT NULL,
  expected_return_time DATETIME(6),
  actual_return_time DATETIME(6),
  applied_rate DECIMAL(10,2) NOT NULL,
  billable_minutes BIGINT NOT NULL DEFAULT 0,
  final_amount DECIMAL(12,2),
  status VARCHAR(32),
  PRIMARY KEY (booking_id),
  KEY idx_bookings_status (status),
  CONSTRAINT fk_booking_customer FOREIGN KEY (customer_user_id) REFERENCES users(user_id),
  CONSTRAINT fk_booking_vehicle FOREIGN KEY (vehicle_vehicle_id) REFERENCES vehicles(vehicle_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS payments (
  payment_id BIGINT NOT NULL AUTO_INCREMENT,
  booking_booking_id BIGINT NOT NULL,
  method VARCHAR(32),
  status VARCHAR(32),
  amount DECIMAL(12,2),
  paid_at DATETIME(6),
  PRIMARY KEY (payment_id),
  UNIQUE KEY uk_payment_booking (booking_booking_id),
  CONSTRAINT fk_payment_booking FOREIGN KEY (booking_booking_id) REFERENCES bookings(booking_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS maintenance_records (
  maintenance_id BIGINT NOT NULL AUTO_INCREMENT,
  vehicle_vehicle_id BIGINT NOT NULL,
  description VARCHAR(1000),
  service_date DATE,
  completion_date DATE,
  PRIMARY KEY (maintenance_id),
  CONSTRAINT fk_maintenance_vehicle FOREIGN KEY (vehicle_vehicle_id) REFERENCES vehicles(vehicle_id)
) ENGINE=InnoDB;
