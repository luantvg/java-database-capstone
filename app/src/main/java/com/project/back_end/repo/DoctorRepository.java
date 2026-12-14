package com.project.back_end.repo;

import com.project.back_end.models.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import java.time.*;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findByEmail(String email);
    @Query("select d from Doctor d where lower(d.name) like lower(concat('%', :name, '%')) order by d.id")
    List<Doctor> search(String name);
}
