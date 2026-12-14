package com.project.back_end.controllers;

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

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired AppointmentRepository visits;
    @Autowired AppointmentService service;
    public record AppointmentDTO(@NotNull Long doctorId,@NotNull @Future LocalDateTime appointmentTime){}
    private Long uid(Jwt j){return ((Number)j.getClaim("uid")).longValue();}
    private void patient(Jwt j){
        if(!"patient".equals(j.getClaimAsString("role")))throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }
    private Appointment owned(Jwt j,Long id){
        patient(j);
        return visits.findById(id).filter(a->a.patient.id.equals(uid(j)) && a.appointmentTime.isAfter(LocalDateTime.now()))
            .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @GetMapping
    public List<Appointment> list(@AuthenticationPrincipal Jwt j,@RequestParam(required=false) LocalDate date){
        if("doctor".equals(j.getClaimAsString("role")))return service.getAppointmentsForDoctor(uid(j),date);
        patient(j);
        return visits.findByPatientIdOrderByAppointmentTime(uid(j));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Appointment book(@AuthenticationPrincipal Jwt j,@Valid @RequestBody AppointmentDTO data){
        patient(j);
        return service.bookAppointment(uid(j),data.doctorId,data.appointmentTime,new Appointment());
    }
    @PutMapping("/{id}")
    public Appointment reschedule(@AuthenticationPrincipal Jwt j,@PathVariable Long id,@Valid @RequestBody AppointmentDTO data){
        return service.bookAppointment(uid(j),data.doctorId,data.appointmentTime,owned(j,id));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@AuthenticationPrincipal Jwt j,@PathVariable Long id){visits.delete(owned(j,id));}
}
@RestControllerAdvice
class Errors {
    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    ResponseEntity<?> conflict(){return ResponseEntity.status(409).body(Map.of("error","Duplicate account or time conflict"));}
}
