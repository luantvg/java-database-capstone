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
public class DoctorService {
    @Autowired DoctorRepository doctors;
    @Autowired AppointmentService visits;
    @Autowired BCryptPasswordEncoder passwords;
    @Autowired TokenService tokens;

    public List<String> getAvailableTimes(Long doctorId,LocalDate date){
        Doctor doctor=doctors.findById(doctorId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        Set<String> free=new TreeSet<>(doctor.availableTimes);
        for(Appointment a:visits.getAppointmentsForDoctor(doctorId,date))
            free.remove(a.appointmentTime.toLocalTime().toString());
        return free.stream().filter(t->date.atTime(LocalTime.parse(t)).isAfter(LocalDateTime.now())).toList();
    }
    public ResponseEntity<?> validateDoctor(String email,String password){
        Doctor d=doctors.findByEmail(email).orElse(null);
        if(d==null || !passwords.matches(password,d.password))
            return ResponseEntity.status(401).body(Map.of("error","Invalid login"));
        return ResponseEntity.ok(tokens.generateToken(d.email,"doctor",d.id));
    }
}
