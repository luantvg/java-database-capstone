package com.project.back_end.models;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.*;

@Document("prescriptions")
public class Prescription {
    @Id public String id;
    @NotNull public Long appointmentId;
    @NotBlank public String medication;
    @NotBlank public String dosage;
}
