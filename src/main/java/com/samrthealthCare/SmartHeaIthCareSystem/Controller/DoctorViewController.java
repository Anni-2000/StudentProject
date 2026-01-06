package com.samrthealthCare.SmartHeaIthCareSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Appointment;
import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;
import com.samrthealthCare.SmartHeaIthCareSystem.Service.AdmindoctorServ;
import com.samrthealthCare.SmartHeaIthCareSystem.Service.AppointmentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DoctorViewController {

	
	 @Autowired
	    private AppointmentService appointmentService;

	    @Autowired
	    private AdmindoctorServ doctorServ;

	    @GetMapping("/doctorLogin")
	    public String showDoctorLoginForm(Model model) {
	        model.addAttribute("doctor", new Doctor());
	        return "doctor-login"; // doctor-login.html
	    }

	    @PostMapping("/doctorLogin")
	    public String doctorLogin(@ModelAttribute("doctor") Doctor formDoctor, HttpSession session, Model model) {
	        Doctor doctor = doctorServ.findByEmail(formDoctor.getEmail());

	        if (doctor != null && doctor.getPassword().equals(formDoctor.getPassword())) {
	            session.setAttribute("loggedInDoctor", doctor); // store in session
	            return "redirect:/doctor/dashboard";
	        } else {
	            model.addAttribute("error", "Invalid email or password");
	            return "doctor-login";
	        }
	    }

	    @GetMapping("/doctor/dashboard")
	    public String doctorDashboard(HttpSession session, Model model) {
	        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
	        if (doctor == null) return "redirect:/doctorLogin";

	        List<Appointment> appointments = appointmentService.getByDoctor(doctor);

	        model.addAttribute("doctor", doctor);
	        model.addAttribute("appointments", appointments);
	        return "doctor-dashboard"; // doctor-dashboard.html
	    }


	    @GetMapping("/doctor/logout")
	    public String logout(HttpSession session) {
	        session.invalidate();
	        return "index";
	    }
	    @GetMapping("/doctor/appointment/{id}/add-notes")
	    public String showPrescriptionForm(@PathVariable Long id, HttpSession session, Model model) {
	        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
	        Appointment appointment = appointmentService.getById(id);

	        // Ensure only the doctor assigned can access
	        if (appointment == null || !appointment.getDoctor().getId().equals(doctor.getId())) {
	            return "redirect:/doctor/dashboard";
	        }

	        model.addAttribute("appointment", appointment);
	        return "add-prescription"; // add-prescription.html
	    }

	    @PostMapping("/doctor/appointment/{id}/save-notes")
	    public String savePrescription(@PathVariable Long id,
	                                   @RequestParam("prescriptionNotes") String notes,
	                                   HttpSession session) {
	        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
	        Appointment appointment = appointmentService.getById(id);

	        if (appointment != null && appointment.getDoctor().getId().equals(doctor.getId())) {
	            appointment.setPrescriptionNotes(notes);
	            appointmentService.updateNotesOnly(appointment); // ✅ use safe method
	        }

	        return "redirect:/doctor/dashboard";
	    }
//control doctor for the availbility time slot
	    @GetMapping("/doctor/update-slot")
	    public String showSlotForm(HttpSession session, Model model) {
	        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
	        if (doctor == null) return "redirect:/doctorLogin";

	        model.addAttribute("doctor", doctor);
	        return "doctor-slot"; // doctor-slot-form.html
	    }

	    @PostMapping("/doctor/update-slot")
	    public String updateSlot(@RequestParam String availabilitySchedule, HttpSession session) {
	        Doctor doctor = (Doctor) session.getAttribute("loggedInDoctor");
	        if (doctor == null) return "redirect:/doctorLogin";

	        doctor.setAvailabilitySchedule(availabilitySchedule);
	        // save updated doctor
	        doctorServ.saveDoctor(doctor);
	        return "redirect:/doctor/dashboard";
	    }

	}


