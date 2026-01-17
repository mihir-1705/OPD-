package com.opd.demo.Controller;

import com.opd.demo.Entity.Patient;
import com.opd.demo.Service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Add patient
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }

    // Get all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    // Search patient (name or phone)
    @GetMapping("/search")
    public List<Patient> searchPatient(@RequestParam String keyword) {

        if (keyword.matches("\\d+")) {
            return patientService.searchByPhone(keyword);
        } else {
            return patientService.searchByName(keyword);
        }
    }

    // Get patient by id
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }
}
