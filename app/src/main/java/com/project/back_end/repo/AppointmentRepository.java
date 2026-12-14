package com.project.back_end.repo;

import com.project.back_end.models.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import java.time.*;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    List<Appointment> findByPatientIdOrderByAppointmentTime(Long id);
    List<Appointment> findByDoctorIdOrderByAppointmentTime(Long id);
    List<Appointment> findByDoctorIdAndAppointmentTimeGreaterThanEqualAndAppointmentTimeLessThanOrderByAppointmentTime(Long id, LocalDateTime start, LocalDateTime end);
}
