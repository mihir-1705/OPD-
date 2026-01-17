package com.opd.demo.Repository;

import com.opd.demo.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Search patient by name (partial match)
    List<Patient> findByNameContainingIgnoreCase(String name);

    // Search patient by phone (partial match)
    List<Patient> findByPhoneContaining(String phone);
}
