package com.project.back_end.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;

@Entity
@Table(name="Appointment")
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @ManyToOne(optional = false) @JoinColumn(name="doctor_id")
    public Doctor doctor;
    @ManyToOne(optional = false) @JoinColumn(name="patient_id")
    public Patient patient;
    @Future @NotNull
    public LocalDateTime appointmentTime;
}
