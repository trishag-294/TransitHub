USE rentflow;
-- Optional starter vehicles. The application seeds equivalent vehicles only when the vehicle table is empty.
-- Run after starting the application once (so Hibernate has created the table), OR rely on DataInitializer.
INSERT INTO vehicles (vehicle_type, vehicle_name, registration_number, brand, model, per_minute_rate, vehicle_status, description)
SELECT 'CAR','City Car','KA01RF1001','Maruti','Swift',5.00,'AVAILABLE','Comfortable compact car'
WHERE NOT EXISTS (SELECT 1 FROM vehicles WHERE registration_number='KA01RF1001');
INSERT INTO vehicles (vehicle_type, vehicle_name, registration_number, brand, model, per_minute_rate, vehicle_status, description)
SELECT 'BIKE','Street Bike','KA01RF2001','Honda','Shine',2.00,'AVAILABLE','Efficient city bike'
WHERE NOT EXISTS (SELECT 1 FROM vehicles WHERE registration_number='KA01RF2001');
INSERT INTO vehicles (vehicle_type, vehicle_name, registration_number, brand, model, per_minute_rate, vehicle_status, description)
SELECT 'ELECTRIC_SCOOTER','Electric Scooter','KA01RF3001','Ather','450X',1.50,'AVAILABLE','Quiet electric scooter'
WHERE NOT EXISTS (SELECT 1 FROM vehicles WHERE registration_number='KA01RF3001');
