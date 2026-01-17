package com.opd.demo.Controller;

import com.opd.demo.Entity.Consultation;
import com.opd.demo.Service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin("*")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    // Save consultation
    @PostMapping
    public Consultation saveConsultation(@RequestParam Long appointmentId,
                                         @RequestParam String vital1,
                                         @RequestParam String vital2,
                                         @RequestParam String notes) {

        return consultationService.saveConsultation(
                appointmentId,
                vital1,
                vital2,
                notes
        );
    }

    // Get consultation history for patient
    @GetMapping("/patient/{patientId}")
    public List<Consultation> getPatientConsultations(@PathVariable Long patientId) {
        return consultationService.getPatientConsultations(patientId);
    }
}
