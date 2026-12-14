# Smart Clinic

A local, AI-assisted educational implementation using fictional records. Do not use real clinical data. The three portals run at the same origin as the Spring Boot API.

## Run locally

Use Java 17, Maven 3.9, MySQL 8 and MongoDB. Create an empty clinic database. As its owner, run the following from this directory in the MySQL client.

```sql
USE clinic;
SOURCE schema.sql
SET @hash = 'REPLACE_WITH_A_BCRYPT_HASH';
SOURCE demo.sql
```

Generate the hash with htpasswd -nBC 10 demo and use only the part after the colon. Supply your own local training password. Demo accounts are admin@example.test, elena@example.test and ana@example.test. All three initially use the chosen password. Create a local MySQL user named clinic with SELECT, INSERT, UPDATE, DELETE and EXECUTE permissions on clinic.*.

```sh
export MYSQL_USER=clinic
read -s MYSQL_PASSWORD
export MYSQL_PASSWORD
export JWT_SECRET="$(openssl rand -hex 32)"
export MYSQL_URL=jdbc:mysql://127.0.0.1:3306/clinic
export MONGO_URI=mongodb://127.0.0.1:27017/clinic
export SERVER_ADDRESS=127.0.0.1
mvn -f app/pom.xml clean package
java -jar app/target/smart-clinic-1.0.0.jar
```

Open http://127.0.0.1:8080/ and select a role. For Docker, build with docker build -t smart-clinic . and pass the environment variables at runtime with database hosts reachable from the container. Publish only to localhost. The GitHub workflow compiles and packages the Java application.

## Verification

POST /api/login accepts JSON fields role, email and password. Use the returned token in an Authorization header with the Bearer scheme. Sessions last 30 minutes. GET /api/doctors accepts name, specialty, date and time. GET /api/doctors/1/availability/2027-01-18 returns unbooked slots. GET /api/appointments returns the authenticated user's appointments. POST /api/appointments accepts doctorId and appointmentTime (ISO local date-time). PUT and DELETE use /api/appointments/{id}. Doctors post appointmentId, medication and dosage to /api/prescriptions. Admins use POST /api/doctors.

See [user stories](user_stories.md), [architecture](schema-architecture.md) and [data model](schema-design.md). This demo omits production hardening, audit trails and password recovery.
