package com.project.back_end.repo;

import com.project.back_end.models.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import java.time.*;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Optional<Patient> findByEmail(String email);
    Optional<Patient> findByEmailOrPhone(String email, String phone);
}
