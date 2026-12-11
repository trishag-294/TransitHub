# RentFlow Viva Questions and Answers

## 1. What is Java?
Java is a class-based, object-oriented programming language that runs on the JVM.

## 2. What is a class?
A class is a blueprint that defines data and behavior for objects.

## 3. What is an object?
An object is a runtime instance of a class.

## 4. What is encapsulation?
Encapsulation hides fields and controls access through methods.

## 5. Where is encapsulation used?
Vehicle and AppUser keep fields private and expose getters and controlled setters.

## 6. What is inheritance?
Inheritance lets a child class reuse and extend a parent class.

## 7. Which classes inherit Vehicle?
Car, Bike and ElectricScooter extend Vehicle.

## 8. What is abstraction?
Abstraction exposes required operations while hiding implementation details.

## 9. How is abstraction used?
Vehicle is abstract and requires each subtype to implement calculateRentalCost.

## 10. What is polymorphism?
One parent type can refer to different child objects and dispatch overridden methods.

## 11. What is method overloading?
Using the same method name with different parameter lists; it is not a major feature in this baseline.

## 12. What is method overriding?
A subclass provides its own implementation of an inherited method.

## 13. What is a constructor?
A constructor initializes an object when it is created.

## 14. What does this mean?
this refers to the current object.

## 15. What does super mean?
super accesses parent behavior or invokes the parent constructor.

## 16. What is an interface?
An interface defines a contract that implementing classes must fulfill.

## 17. What is an enum?
An enum represents a fixed set of named constants, such as BookingStatus.

## 18. What is ArrayList?
ArrayList is a resizable list implementation; the application uses List APIs for collections.

## 19. What are generics?
Generics parameterize types so the compiler can check type safety.

## 20. What is a HashMap?
HashMap stores key-value pairs; it is not required in the core rental flow.

## 21. What is exception handling?
It handles abnormal conditions using try/catch/throw and exception types.

## 22. Why custom exceptions?
They express domain-specific failures such as unavailable vehicles.

## 23. What is BigDecimal?
A decimal arithmetic type appropriate for monetary values.

## 24. Why not double for money?
Binary floating-point cannot exactly represent many decimal fractions.

## 25. What is Duration?
Duration measures a time-based amount between temporal values.

## 26. How are partial minutes billed?
Elapsed seconds are rounded up using (seconds + 59) / 60.

## 27. What is Spring Boot?
Spring Boot simplifies configuring and running Spring applications.

## 28. What is Spring MVC?
Spring MVC maps HTTP requests to controller methods and responses.

## 29. What is dependency injection?
The framework supplies an object's required dependencies.

## 30. What is Spring Data JPA?
It provides repository abstractions for database access.

## 31. What is Hibernate?
Hibernate is an ORM implementation that maps Java entities to relational tables.

## 32. What is an entity?
An entity is a Java class mapped to a database table.

## 33. What is a primary key?
A primary key uniquely identifies a row.

## 34. What is a foreign key?
A foreign key links a row to a row in another table.

## 35. What is a transaction?
A transaction groups database operations into an atomic unit.

## 36. What is pessimistic locking?
It locks a database row while a transaction checks and changes it.

## 37. Why lock a vehicle row?
It prevents two concurrent transactions from both renting the same available vehicle.

## 38. What is BCrypt?
BCrypt is a salted password-hashing algorithm used by Spring Security.

## 39. What is role-based authorization?
It grants or denies access based on a user's role.

## 40. What is a scheduled task?
A method invoked periodically by a scheduler, such as overdue detection.

## 41. What is a unit test?
A test that checks a small unit of behavior in isolation.

## 42. Is UPI payment real here?
No. UPI and cash are simulated payment records; no money is transferred.

## 43. Why save the rate on Booking?
So a later admin rate change does not alter an existing rental's bill.

## 44. What is Thymeleaf?
A server-side template engine that renders dynamic HTML.

## 45. What is Maven?
A build and dependency management tool for Java projects.

## Diagrams

See `project_architecture.md` for the Mermaid architecture flowchart and ER diagram. The source code is the authority for implemented behavior; planned features are identified in the project report and README.
