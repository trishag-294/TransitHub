# RentFlow – Smart Vehicle Rental and Fleet Management

RentFlow is a beginner-oriented Spring Boot monolith for renting cars, bikes and electric scooters. It demonstrates Java OOP, Spring MVC, Spring Data JPA, Spring Security, MySQL and server-side per-minute billing.

## What is implemented

- Customer registration and BCrypt password hashing; form login and role-based admin URL protection.
- Vehicle listing and text filtering; sample car, bike and electric scooter.
- Rental start/return using server timestamps, a saved rate snapshot and partial-minute rounding UP.
- Admin rate editing and vehicle maintenance start/completion.
- Scheduled overdue status detection (no penalty).
- Simulated UPI/cash payment record and duplicate-payment protection.
- JUnit billing tests.

This is a college mini-project baseline, not a production fleet platform. See **Known limitations** below before presenting it as complete.

## Software requirements

- JDK 17 (set `JAVA_HOME` to JDK 17).
- VS Code and the Java Extension Pack.
- MySQL Server 8 and MySQL Workbench.
- Internet access for the first Maven dependency download.
- Maven 3.9+ for the included lightweight launcher, or bootstrap the official Maven Wrapper as described below.

MySQL is an external server; it is not included in the ZIP.

## Windows setup (step by step)

1. Install JDK 17 and verify in Command Prompt: `java -version`.
2. Install VS Code and the **Extension Pack for Java**.
3. Install MySQL 8 Server and MySQL Workbench. Start the MySQL service.
4. Extract `RentFlow.zip`.
5. In VS Code choose **File → Open Folder** and select the extracted `RentFlow` folder.
6. In MySQL Workbench connect to your local server. Open `database/create_database.sql` and click the lightning-bolt Execute button. This creates database `rentflow`.
7. Configure the database login. You can copy `.env.example` as a reference (Spring does not automatically load `.env`); in PowerShell, for the current terminal:
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   ```
   Optionally set `$env:DB_URL="jdbc:mysql://localhost:3306/rentflow?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata"`.
8. Run the application from the VS Code terminal:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```
   The launcher uses an installed Maven executable. If Maven is not installed, install Maven 3.9+ or bootstrap the official Maven Wrapper once:
   ```powershell
   mvn -N wrapper:wrapper
   ```
   The official wrapper generates its own `.mvn/wrapper/maven-wrapper.jar` and scripts; the generated wrapper files can replace this project's lightweight launcher. Maven downloads dependencies on first build.
9. Open `http://localhost:8080` in your browser.
10. Development admin login (change before sharing/deployment):
    - Email: `admin@rentflow.local`
    - Password: `Admin@12345`
    These values are configurable with `ADMIN_EMAIL` and `ADMIN_PASSWORD`. The account is seeded only if it does not already exist.
11. Register a customer at `/register`, sign in, choose an available vehicle, select an expected return time, then return and pay.

## Run tests

```powershell
.\mvnw.cmd test
```

Build a runnable jar:

```powershell
.\mvnw.cmd clean package
java -jar target/rentflow-1.0.0.jar
```

## Database notes

`database/create_database.sql` creates the database and all five tables with keys and indexes. On startup, Hibernate validates/updates the entity mappings (`spring.jpa.hibernate.ddl-auto=update`) and `DataInitializer` inserts a development admin plus three sample vehicles if absent. `database/insert_sample_data.sql` is optional and idempotent for the three registration numbers.

## How the application works

- Browser pages are Thymeleaf templates under `src/main/resources/templates`.
- Forms submit to Spring MVC controllers.
- Controllers call service classes; services apply business rules and repositories persist entities through Hibernate/JPA.
- Spring Security protects the dashboard and `/admin/**`.
- Rental billing is calculated by `RentalBillingService`, never from a browser timer or submitted amount.

## Common issues

- **Access denied / login failure:** confirm `DB_USERNAME` and `DB_PASSWORD`; ensure MySQL service is running.
- **Unknown database `rentflow`:** execute `database/create_database.sql`.
- **Port 8080 already in use:** stop the other application or change `server.port`.
- **Java version error:** confirm `java -version` reports 17 and VS Code uses the same JDK.
- **Maven cannot download dependencies:** check internet/proxy settings.

## Known limitations and verification status

This ZIP was assembled in an environment without Maven and without internet access, so Maven compilation and JUnit execution could not be performed here. The included `mvnw` / `mvnw.cmd` are lightweight launchers that delegate to installed Maven; they are **not** the official Maven Wrapper bootstrap jar. Use the bootstrap command above to generate official wrapper files if you need a self-contained Maven launcher.

The current UI provides customer registration/login, vehicle listing, rental start/return, payment and admin rate/maintenance actions. It does not yet implement a full vehicle create/edit/delete screen, customer management screen, invoice PDF/download, payment collection approval workflow, live second-by-second rental timer, full revenue analytics, or a complete automated integration/concurrency/authorization test suite. The server remains the billing source of truth. Do not describe these unimplemented items as available.
