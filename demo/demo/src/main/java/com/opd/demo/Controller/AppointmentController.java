package com.opd.demo.Controller;

import com.opd.demo.Entity.Appointment;
import com.opd.demo.Service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book appointment
    @PostMapping
    public Appointment bookAppointment(@RequestParam Long patientId,
                                       @RequestParam String doctorName,
                                       @RequestParam String dateTime) {

        LocalDateTime appointmentTime = LocalDateTime.parse(dateTime);

        return appointmentService.bookAppointment(patientId, doctorName, appointmentTime);
    }

    // Get today's appointments
    @GetMapping("/today")
    public List<Appointment> getTodayAppointments() {
        return appointmentService.getTodayAppointments();
    }

    // Get appointments of a patient
    @GetMapping("/patient/{patientId}")
    public List<Appointment> getPatientAppointments(@PathVariable Long patientId) {
        return appointmentService.getPatientAppointments(patientId);
    }

    // Get appointment by id
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    // Update appointment status
    @PutMapping("/{id}/status")
    public void updateStatus(@PathVariable Long id,
                             @RequestParam String status) {

        appointmentService.updateStatus(id, status);
    }
}
