CREATE TABLE Admin(id BIGINT PRIMARY KEY AUTO_INCREMENT, username VARCHAR(120) NOT NULL UNIQUE, password VARCHAR(100) NOT NULL);
CREATE TABLE Doctor(id BIGINT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100) NOT NULL, email VARCHAR(120) UNIQUE NOT NULL, specialty VARCHAR(80) NOT NULL, password VARCHAR(100) NOT NULL);
CREATE TABLE DoctorTimes(doctor_id BIGINT NOT NULL, slot VARCHAR(5) NOT NULL, PRIMARY KEY(doctor_id,slot), FOREIGN KEY(doctor_id) REFERENCES Doctor(id));
CREATE TABLE Patient(id BIGINT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100) NOT NULL, email VARCHAR(120) UNIQUE NOT NULL, phone VARCHAR(20) UNIQUE NOT NULL, password VARCHAR(100) NOT NULL);
CREATE TABLE Appointment(id BIGINT PRIMARY KEY AUTO_INCREMENT, doctor_id BIGINT NOT NULL, patient_id BIGINT NOT NULL, appointmentTime DATETIME NOT NULL, FOREIGN KEY(doctor_id) REFERENCES Doctor(id), FOREIGN KEY(patient_id) REFERENCES Patient(id), UNIQUE(doctor_id,appointmentTime), UNIQUE(patient_id,appointmentTime));
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN reportDay DATE)
SELECT d.id, d.name, DATE(a.appointmentTime) AS visit_date, COUNT(*) AS appointments FROM Doctor d JOIN Appointment a ON d.id=a.doctor_id WHERE DATE(a.appointmentTime)=reportDay GROUP BY d.id,d.name,DATE(a.appointmentTime) ORDER BY d.id;
CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN reportYear INT,IN reportMonth INT)
SELECT d.id,d.name,COUNT(DISTINCT a.patient_id) AS patients FROM Doctor d JOIN Appointment a ON d.id=a.doctor_id WHERE YEAR(a.appointmentTime)=reportYear AND MONTH(a.appointmentTime)=reportMonth GROUP BY d.id,d.name ORDER BY patients DESC,d.id LIMIT 1;
CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN reportYear INT)
SELECT d.id,d.name,COUNT(DISTINCT a.patient_id) AS patients FROM Doctor d JOIN Appointment a ON d.id=a.doctor_id WHERE YEAR(a.appointmentTime)=reportYear GROUP BY d.id,d.name ORDER BY patients DESC,d.id LIMIT 1;
