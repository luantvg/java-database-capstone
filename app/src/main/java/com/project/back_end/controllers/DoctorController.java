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
@RequestMapping("/api")
public class DoctorController {
    @Autowired DoctorService service;
    @Autowired DoctorRepository doctors;
    @Autowired PatientRepository patients;
    @Autowired AdminRepository admins;
    @Autowired TokenService tokens;
    @Autowired BCryptPasswordEncoder passwords;

    public record Login(@NotBlank String role,@NotBlank String email,@NotBlank String password){}
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody Login l){
        if(l.role.equals("doctor"))return service.validateDoctor(l.email,l.password);
        if(l.role.equals("admin")){
            Admin a=admins.findByUsername(l.email).orElse(null);
            if(a!=null && passwords.matches(l.password,a.password))
                return ResponseEntity.ok(tokens.generateToken(a.username,"admin",a.id));
        }
        if(l.role.equals("patient")){
            Patient p=patients.findByEmailOrPhone(l.email,l.email).orElse(null);
            if(p!=null && passwords.matches(l.password,p.password))
                return ResponseEntity.ok(tokens.generateToken(p.email,"patient",p.id));
        }
        return ResponseEntity.status(401).body(Map.of("error","Invalid login"));
    }

    @GetMapping("/doctors/{id}/availability/{date}")
    public ResponseEntity<?> availability(@AuthenticationPrincipal Jwt token,@PathVariable Long id,@PathVariable LocalDate date){
        // Spring Security verifies the bearer signature and expiration before dispatch.
        if(token==null || token.getSubject()==null)return ResponseEntity.status(401).build();
        return ResponseEntity.ok(Map.of("doctorId",id,"date",date,"availableTimes",service.getAvailableTimes(id,date)));
    }
    @GetMapping("/doctors")
    public List<Doctor> list(@RequestParam(defaultValue="") String name,@RequestParam(required=false) String specialty,
            @RequestParam(required=false) String time,@RequestParam(required=false) LocalDate date){
        return doctors.search(name).stream().filter(d->specialty==null || specialty.equalsIgnoreCase(d.specialty))
            .filter(d->time==null || (date==null?d.availableTimes:service.getAvailableTimes(d.id,date)).contains(time)).toList();
    }
    @PostMapping("/doctors")
    public ResponseEntity<?> add(@AuthenticationPrincipal Jwt token,@Valid @RequestBody Doctor d){
        if(!"admin".equals(token.getClaimAsString("role")))return ResponseEntity.status(403).build();
        d.id=null;
        d.password=passwords.encode(d.password);
        return ResponseEntity.status(201).body(doctors.save(d));
    }
}
