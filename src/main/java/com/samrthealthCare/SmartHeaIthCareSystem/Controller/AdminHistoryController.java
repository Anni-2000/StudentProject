package com.samrthealthCare.SmartHeaIthCareSystem.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Appointment;
import com.samrthealthCare.SmartHeaIthCareSystem.Service.AppointmentService;

@Controller
public class AdminHistoryController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/appointments/all")
    public String viewAllAppointments(Model model) {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);
        return "all-appointment-history"; // Thymeleaf page name
    }
    
    @GetMapping("/appointments/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment == null) {
            return "redirect:/appointments/all";
        }
        model.addAttribute("appointment", appointment);
        return "edit-appointment-form"; // New Thymeleaf page for editing
    }

    @PostMapping("/appointments/update")
    public String updateAppointment(@RequestParam Long id,
                                    @RequestParam String appointmentDate,
                                    @RequestParam String timeSlot,
                                    @RequestParam String status) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment != null) {
            appointment.setAppointmentDate(LocalDate.parse(appointmentDate));
            appointment.setTimeSlot(timeSlot);
            appointment.setStatus(status);
            appointmentService.save(appointment);
        }
        return "redirect:/appointments/all";
    }

    @GetMapping("/appointments/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        Appointment appointment = appointmentService.getById(id);
        if (appointment != null) {
            appointmentService.delete(id); // or permanently delete with appointmentRepository.deleteById(id)
        }
        return "redirect:/appointments/all";
    }
}

