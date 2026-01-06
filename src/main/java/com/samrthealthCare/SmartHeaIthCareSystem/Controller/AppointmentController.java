package com.samrthealthCare.SmartHeaIthCareSystem.Controller;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Appointment;
import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;
import com.samrthealthCare.SmartHeaIthCareSystem.Repository.Admindoct;
import com.samrthealthCare.SmartHeaIthCareSystem.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private Admindoct doctorRepository;

    // Show appointment booking form
    @GetMapping("/book/{doctorId}")
    public String showBookingForm(@PathVariable Long doctorId, @RequestParam String name, Model model) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        if (doctor == null) {
            return "redirect:/userviewdoctors";
        }

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);

        model.addAttribute("doctorName", name);
        model.addAttribute("appointment", appointment);
        return "appointment-form";
    }

    // Submit appointment form
    @PostMapping("/bookAppointment")
    public String bookAppointment(@ModelAttribute Appointment appointment, Model model) {
        try {
            appointmentService.save(appointment);
            return "redirect:/appointmentSuccess";
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            return "appointment-form";
        }
    }

    // View consultation history
   

    // Cancel appointment
    @GetMapping("/appointment/history")
    public String viewHistory(@RequestParam(required = false) String patientName, Model model) {
        if (patientName == null || patientName.isEmpty()) {
            model.addAttribute("error", "Patient name is required to view history.");
            return "error-page"; // Create a simple error page or redirect to homepage
        }

        List<Appointment> appointments = appointmentService.getHistory(patientName);
        model.addAttribute("appointments", appointments);
        model.addAttribute("patientName", patientName);
        return "appointment-history";
    }



    @GetMapping("/appointment/reschedule/{id}")
    public String showRescheduleForm(@PathVariable Long id, Model model) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment == null) {
            return "redirect:/appointment/history"; // fallback
        }
        model.addAttribute("appointment", appointment);
        return "resechdule-form"; // Thymeleaf form must match
    }

    @PostMapping("/appointment/reschedule")
    public String rescheduleAppointment(@RequestParam Long id,
                                        @RequestParam String newDate,
                                        @RequestParam String newTimeSlot,
                                        Model model) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment == null) {
            model.addAttribute("error", "Appointment not found.");
            return "error-page";
        }

        try {
            appointmentService.reschedule(id, LocalDate.parse(newDate), newTimeSlot);
            return "redirect:/appointment/history?patientName=" + appointment.getPatientName();
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("appointment", appointment);
            return "resechdule-form";
        }
    }

    


    // Simple success page
    @GetMapping("/appointmentSuccess")
    public String appointmentSuccess() {
        return "appointment-successfully";
    }
    @GetMapping("/enterpatientname")
    public String patientname() {
        return "PatientHistory";
    }
    @GetMapping("/cancel/{id}")
    public String cancelAppointment(@PathVariable Long id, @RequestParam String patientName) {
        appointmentService.cancel(id);
        return "redirect:/appointment/history?patientName=" + patientName;
    }
   
    
}
    

