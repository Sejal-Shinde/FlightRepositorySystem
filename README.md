# Flight Repository System

Spring Boot demo app (H2) — Flight search, booking, wallet management.

Run:
```
mvn spring-boot:run
```

APIs:
- GET /api/flights/search?source=Hyderabad&destination=Mumbai
- POST /api/bookings  { "userId":1, "flightId":1, "seats":2 }

H2 console: http://localhost:8080/h2-console (jdbc:h2:mem:testdb)
