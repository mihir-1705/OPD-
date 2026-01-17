package com.opd.demo.Service;

import com.opd.demo.Entity.Appointment;
import com.opd.demo.Entity.Consultation;
import com.opd.demo.Repository.AppointmentRepository;
import com.opd.demo.Repository.ConsultationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final AppointmentRepository appointmentRepository;

    public ConsultationService(ConsultationRepository consultationRepository,
                               AppointmentRepository appointmentRepository) {
        this.consultationRepository = consultationRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // Save consultation and mark appointment completed
    public Consultation saveConsultation(Long appointmentId,
                                         String vital1,
                                         String vital2,
                                         String notes) {

        Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);

        if (appointment == null) {
            return null;
        }

        Consultation consultation = new Consultation();
        consultation.setAppointment(appointment);
        consultation.setVital1(vital1);
        consultation.setVital2(vital2);
        consultation.setNotes(notes);
        consultation.setCompletedAt(LocalDateTime.now());

        // Update appointment status
        appointment.setStatus("COMPLETED");
        appointmentRepository.save(appointment);

        return consultationRepository.save(consultation);
    }

    // Get consultation history of a patient
    public List<Consultation> getPatientConsultations(Long patientId) {
        return consultationRepository.findByAppointment_Patient_Id(patientId);
    }
}
