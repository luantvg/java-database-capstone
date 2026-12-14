# 1. Architecture

Smart Clinic has three layers. A browser renders the role-specific pages in HTML, CSS and JavaScript. Spring Boot handles REST requests, JWT verification and domain rules. Spring Data JPA stores scheduling data in MySQL, while MongoTemplate writes prescription documents to MongoDB.

# 2. Booking workflow

1. The patient authenticates and gets a short-lived bearer token.
2. The browser requests doctors matching a name.
3. The patient chooses a date and the doctor service subtracts booked slots.
4. The browser posts a doctor ID and a future appointment time.
5. Spring Security verifies the JWT and the controller reads the patient ID from the signed claims.
6. The service checks the slot and JPA inserts the appointment. Unique keys prevent double bookings.
7. The API returns the saved appointment or an error and the portal refreshes the schedule.
