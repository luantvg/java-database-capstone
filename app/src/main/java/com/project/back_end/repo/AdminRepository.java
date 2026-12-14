package com.project.back_end.repo;

import com.project.back_end.models.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import java.time.*;

public interface AdminRepository extends JpaRepository<Admin,Long> {
    Optional<Admin> findByUsername(String username);
}
