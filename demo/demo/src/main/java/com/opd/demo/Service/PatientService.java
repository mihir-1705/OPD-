package com.opd.demo.Service;

import com.opd.demo.Entity.Patient;
import com.opd.demo.Repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Add or update patient
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Search by name
    public List<Patient> searchByName(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }

    // Search by phone
    public List<Patient> searchByPhone(String phone) {
        return patientRepository.findByPhoneContaining(phone);
    }

    // Get patient by id
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }
}
