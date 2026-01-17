package com.opd.demo.Repository;

import com.opd.demo.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Fetch today's appointments
    List<Appointment> findByAppointmentTimeBetween(LocalDateTime start, LocalDateTime end);

    // Fetch all appointments of a patient
    List<Appointment> findByPatientId(Long patientId);
}
