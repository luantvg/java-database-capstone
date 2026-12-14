package com.project.back_end.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;

@Entity
@Table(name="Patient")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank public String password;
    @NotBlank @Size(max=100) public String name;
    @Email @NotBlank @Size(max=120) public String email;
    @NotBlank public String phone;
}
