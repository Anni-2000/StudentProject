package com.samrthealthCare.SmartHeaIthCareSystem.Controller;

import com.samrthealthCare.SmartHeaIthCareSystem.Service.AdmindoctorServ;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientController {

    private final AdmindoctorServ doctorServ;

    @Autowired
    public PatientController(AdmindoctorServ doctorServ) {
        this.doctorServ = doctorServ;
    }
  

    
    // User view for listing doctors without edit/delete actions
    @GetMapping("/userviewdoctors")
    public String listDoctorsForUser(Model model) {
        model.addAttribute("doctors", doctorServ.getAllDoctors());
        return "userviewdoctors"; // userdoctorview-list.html for read-only display
    }
    
    
}
