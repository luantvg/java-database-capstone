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

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.validation.BindingResult;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    @Autowired MongoTemplate mongo;
    @Autowired AppointmentRepository visits;
    @PostMapping
    public ResponseEntity<?> save(@AuthenticationPrincipal Jwt token,@Valid @RequestBody Prescription body,BindingResult errors){
        // The configured JWT resource server rejects invalid signatures and expired bearer tokens.
        if(token==null || !"doctor".equals(token.getClaimAsString("role")))
            return ResponseEntity.status(403).body(Map.of("error","Doctor access required"));
        if(errors.hasErrors())return ResponseEntity.badRequest().body(Map.of("error","Appointment, medication and dosage required"));
        Long doctorId=((Number)token.getClaim("uid")).longValue();
        if(visits.findById(body.appointmentId).filter(a->doctorId.equals(a.doctor.id)).isEmpty())
            return ResponseEntity.status(404).body(Map.of("error","Appointment not found"));
        body.id=null;
        return ResponseEntity.status(201).body(Map.of("message","Prescription saved","id",mongo.insert(body).id));
    }
}
