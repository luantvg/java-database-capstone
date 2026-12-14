package com.project.back_end.services;

import com.project.back_end.models.*;
import com.project.back_end.repo.*;
import com.project.back_end.services.*;
import java.time.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@Service
public class AppointmentService {
    @Autowired AppointmentRepository visits;
    @Autowired PatientRepository patients;
    @Autowired DoctorRepository doctors;

    public List<Appointment> getAppointmentsForDoctor(Long id,LocalDate date){
        if(date==null)return visits.findByDoctorIdOrderByAppointmentTime(id);
        return visits.findByDoctorIdAndAppointmentTimeGreaterThanEqualAndAppointmentTimeLessThanOrderByAppointmentTime(
            id,date.atStartOfDay(),date.plusDays(1).atStartOfDay());
    }
    public Appointment bookAppointment(Long patientId,Long doctorId,LocalDateTime when,Appointment visit){
        Doctor d=doctors.findById(doctorId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        if(when.getSecond()!=0 || when.getNano()!=0 || !d.availableTimes.contains(when.toLocalTime().toString()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        visit.patient=patients.findById(patientId).orElseThrow();
        visit.doctor=d;
        visit.appointmentTime=when;
        return visits.saveAndFlush(visit);
    }
}
