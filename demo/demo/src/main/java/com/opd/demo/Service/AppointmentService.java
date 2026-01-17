package com.opd.demo.Service;

import com.opd.demo.Entity.Appointment;
import com.opd.demo.Entity.Patient;
import com.opd.demo.Repository.AppointmentRepository;
import com.opd.demo.Repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    // Book appointment
    public Appointment bookAppointment(Long patientId,
                                       String doctorName,
                                       LocalDateTime appointmentTime) {

        Patient patient = patientRepository.findById(patientId).orElse(null);

        if (patient == null) {
            return null;
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctorName(doctorName);
        appointment.setAppointmentTime(appointmentTime);
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);
    }

    // Get today's appointments
    public List<Appointment> getTodayAppointments() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        return appointmentRepository.findByAppointmentTimeBetween(startOfDay, endOfDay);
    }

    // Get appointments of a patient
    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    // Get appointment by id
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    // Update appointment status
    public void updateStatus(Long appointmentId, String status) {

        Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);

        if (appointment != null) {
            appointment.setStatus(status);
            appointmentRepository.save(appointment);
        }
    }
}
