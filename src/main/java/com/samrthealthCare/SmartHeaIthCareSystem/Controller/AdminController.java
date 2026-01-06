package com.samrthealthCare.SmartHeaIthCareSystem.Controller;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Admin;
import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;
import com.samrthealthCare.SmartHeaIthCareSystem.Service.AdmindoctorServ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AdminController {

    private final AdmindoctorServ doctorService;

    @Autowired
    public AdminController(AdmindoctorServ doctorService) {
        this.doctorService = doctorService;
    }

    // Home page
    @GetMapping("/")
    public String home() {
        return "index"; // Points to login.html
    }

    // Admin login page
    @GetMapping("/Adminpage")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new Admin());
        return "adminlogin"; // adminlogin.html
    }

    // Handle admin login
    @PostMapping("/login")
    public String login(@ModelAttribute("user") Admin user, Model model) {
        if ("admin".equals(user.getAdminusername()) && "1234".equals(user.getPassword())) {
            return "redirect:/doctors"; // Admin dashboard: list of doctors
        } else {
            model.addAttribute("error", "Invalid username or password");
            model.addAttribute("user", new Admin());
            return "adminlogin";
        }
    }

    // List all doctors
    @GetMapping("/doctors")
    public String listDoctors(Model model) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        model.addAttribute("doctors", doctors);
        return "doctor-list"; // doctor-list.html
    }

    // Show form to add a new doctor
    @GetMapping("/doctors/new")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form"; // doctor-form.html
    }

    // Save a new or updated doctor
    @PostMapping("/doctors/save")
    public String saveDoctor(@ModelAttribute("doctor") Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return "redirect:/doctors";
    }

    // Show form to edit an existing doctor
    @GetMapping("/doctors/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        return "doctor-form"; // Reusing the same form
    }

    // Delete a doctor
    // Delete a doctor 
    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/doctors";
    }

}
