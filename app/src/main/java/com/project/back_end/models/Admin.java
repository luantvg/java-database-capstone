package com.project.back_end.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
import java.time.*;

@Entity
@Table(name="Admin")
public class Admin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank public String password;
    @NotBlank public String username;
}
