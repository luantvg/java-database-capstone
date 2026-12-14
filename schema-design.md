# Smart Clinic data design

The relational core uses MySQL 8. See [schema.sql](schema.sql) for executable DDL and the three stored reports. All fields below are required. Numeric IDs are generated BIGINT primary keys except for the composite key on DoctorTimes.

| Table | Columns | Constraints |
| --- | --- | --- |
| Admin | id BIGINT, username VARCHAR(120), password VARCHAR(100) | Unique username, BCrypt password hash |
| Doctor | id BIGINT, name VARCHAR(100), specialty VARCHAR(80), email VARCHAR(120), password VARCHAR(100) | Unique email, BCrypt password hash |
| DoctorTimes | doctor_id BIGINT, slot VARCHAR(5) | Composite key (doctor_id, slot). Doctor FK references Doctor.id. Local times use HH:mm. |
| Patient | id BIGINT, name VARCHAR(100), email VARCHAR(120), phone VARCHAR(20), password VARCHAR(100) | Email and phone each unique, BCrypt password hash |
| Appointment | id BIGINT, doctor_id BIGINT, patient_id BIGINT, appointmentTime DATETIME | Foreign keys to Doctor.id and Patient.id. Unique pairs of doctor and time, and patient and time. |

One doctor has many time slots. Each visit links one doctor to one patient. The application subtracts booked slots from the recurring schedule for a date in clinic local time. A database constraint resolves concurrent requests for the same slot.

## MongoDB

The prescriptions collection contains documents with _id (ObjectId), appointmentId (long), medication (string) and dosage (string). The API verifies the appointment and its doctor against MySQL before inserting a document. There is no cross-store foreign key. A production system needs retention and reconciliation for canceled visits.
