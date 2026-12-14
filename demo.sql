-- Use only in a new local demo. Supply @hash as a BCrypt hash before sourcing.
INSERT INTO Admin(username,password) VALUES ('admin@example.test',@hash);
INSERT INTO Doctor(name,email,specialty,password) VALUES ('Elena Cruz','elena@example.test','Cardiology',@hash),('Mateo Silva','mateo@example.test','Neurology',@hash);
INSERT INTO DoctorTimes VALUES(1,'09:00'),(1,'10:00'),(1,'11:00'),(1,'15:00'),(2,'09:00'),(2,'14:00');
INSERT INTO Patient(name,email,phone,password) VALUES
('Ana Luna','ana@example.test','2025550101',@hash),('Leo Ruiz','leo@example.test','2025550102',@hash),('Iris Sol','iris@example.test','2025550103',@hash),('Noel Paz','noel@example.test','2025550104',@hash),('Eva Gil','eva@example.test','2025550105',@hash);
INSERT INTO Appointment(doctor_id,patient_id,appointmentTime) VALUES (1,1,'2027-01-18 09:00'),(1,2,'2027-01-18 10:00'),(1,3,'2027-01-18 11:00'),(1,4,'2027-01-19 15:00'),(2,1,'2027-01-20 14:00');
