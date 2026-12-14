# Smart Clinic user stories

## Admin

1. As an administrator, I want to sign in to the admin portal so I can manage the provider directory. A valid account opens registration. Incorrect credentials leave the form open.
2. As an administrator, I want to register doctors with a name, specialty, email and initial password so they can access their schedule. Duplicate emails return a conflict.
3. As an administrator, I want to specify available times so patients can book only offered slots. Invalid times are rejected and duplicate slots are stored once.

## Doctor

4. As a doctor, I want to sign in under my own account so I see only visits assigned to me. A patient cannot access my full schedule.
5. As a doctor, I want to filter appointments by day so I can prepare for consultations. Each row shows the date, time and patient in chronological order.
6. As a doctor, I want to record a prescription against my patient's appointment so the care record includes the medication and dosage. The API requires both fields and checks visit ownership.

## Patient

7. As a patient, I want to find doctors by name, specialty or time so I can choose a suitable provider. A partial name search ignores case. The API also supports specialty and time.
8. As a patient, I want to book a future appointment so I can reserve my chosen slot. A conflicting booking is rejected and the slot disappears from availability.
9. As a patient, I want to view, reschedule or cancel my future appointments so I can adapt my care plan. I can change only my own bookings. Rescheduling is available via PUT.
