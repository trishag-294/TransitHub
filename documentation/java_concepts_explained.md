# Java concepts in RentFlow

| Concept | Definition and reason | Implementation / viva demonstration |
|---|---|---|
| Class and object | A class is a blueprint; an object is an instance. | `Car`, `Bike`, `AppUser`; each seeded vehicle is an object. |
| Encapsulation | Keep fields private and expose controlled methods. | `Vehicle` has private fields and getters/setters. Explain why the rate setter validates input. |
| Inheritance | A child class reuses parent state/behavior. | `Car`, `Bike`, `ElectricScooter` extend abstract `Vehicle`. |
| Abstraction | Expose essential behavior while hiding implementation. | `Vehicle` is abstract and declares `calculateRentalCost`. |
| Polymorphism | A parent reference can refer to different child objects. | `Vehicle` references returned by JPA can represent any subtype; each subtype overrides the cost method. |
| Method overriding | A child supplies its own implementation. | `calculateRentalCost` in each vehicle subclass. |
| Constructors | Initialize a new object. | Protected no-argument constructors support JPA; public constructors initialize sample vehicles. |
| `this` | Refers to the current object. | Entity constructors assign arguments to fields, e.g. `this.fullName`. |
| `super` | Calls a parent constructor or member. | Vehicle subclass constructors call `super(...)`. |
| Static members | Belong to the class rather than one object. | The application uses enum constants and static factory APIs; no custom static counter is needed in the core flow. |
| `final` | Prevents reassignment/overriding/inheritance depending on use. | `final` fields are used for injected service dependencies. |
| Interface | Defines a contract implemented by classes. | Spring Data repository interfaces extend `JpaRepository`; payment strategy interface is a planned extension, not currently implemented. |
| Collections | Store groups of objects. | `List` in repository results; `List.of` in seed data. |
| Generics | Parameterize a type for compile-time safety. | `JpaRepository<Vehicle, Long>` and `List<Vehicle>`. |
| Exceptions | Represent exceptional conditions. | Custom exceptions in `exception/`; services reject unavailable vehicles and invalid operations. |
| Enum | A fixed set of named values. | `VehicleStatus`, `BookingStatus`, `UserRole`, payment enums. |
| Java Time API | Model date/time safely. | `LocalDateTime` stores rental timestamps; `Duration` computes elapsed seconds. |
| Lambda / Stream | Express collection operations concisely. | `OverdueRentalScheduler` filters bookings; `getAvailableVehicles` filters vehicles. |
| BigDecimal | Decimal arithmetic suitable for currency. | `RentalBillingService` multiplies a rate by billable minutes. |
| Transactions | Group database operations atomically. | `@Transactional` rental start/return locks and updates vehicle/booking together. |
| Pessimistic locking | Lock a database row while a transaction decides availability. | `VehicleRepository.findByIdForUpdate`; prevents simultaneous rental starts for the same vehicle. |
| Scheduling | Run a task periodically. | `@Scheduled` in `OverdueRentalScheduler`. |
| BCrypt | One-way password hashing with salt. | `SecurityConfiguration` encodes passwords; plaintext passwords are not stored. |

## Billing walkthrough

`RentalBillingService.calculateBillableMinutes(start, end)` uses `Duration.between(...).getSeconds()`. `(seconds + 59) / 60` rounds a partial minute upward. The service enforces at least one minute. `calculateAmount` multiplies the saved booking rate by minutes using `BigDecimal`.

For a start at 10:00:00 and return at 11:15:20, elapsed seconds are 4,520; `(4520 + 59) / 60 = 76` billable minutes. At ₹5/minute the total is ₹380. The browser cannot submit the final price.

## Viva demonstration order

1. Open `Vehicle.java`, then `Car.java`, `Bike.java` and `ElectricScooter.java` to explain abstraction, inheritance and overriding.
2. Open `RentalBillingService.java` to explain `Duration`, rounding and `BigDecimal`.
3. Open `VehicleRentalService.java` and `VehicleRepository.java` to explain transaction and pessimistic row lock.
4. Open `SecurityConfiguration.java` to explain BCrypt and roles.
5. Open `OverdueRentalScheduler.java` to explain scheduled processing.
6. Open the test class to explain assertions and boundary cases.
