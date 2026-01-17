package com.opd.demo.Repository;

import com.opd.demo.Entity.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    // Fetch consultation history for a patient
    List<Consultation> findByAppointment_Patient_Id(Long patientId);
}
