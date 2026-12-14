package com.project.back_end.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;

@Entity
@Table(name="Doctor")
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank public String password;
    @NotBlank @Size(max=100) public String name;
    @Email @NotBlank @Size(max=120) public String email;
    @NotBlank @Size(max=80) public String specialty;
    @ElementCollection(fetch=FetchType.EAGER)
    @CollectionTable(name="DoctorTimes",joinColumns=@JoinColumn(name="doctor_id"))
    @Column(name="slot")
    @NotEmpty public Set<@Pattern(regexp="([01][0-9]|2[0-3]):[0-5][0-9]") String> availableTimes = new TreeSet<>();
}
