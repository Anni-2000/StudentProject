package com.samrthealthCare.SmartHeaIthCareSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;
import com.samrthealthCare.SmartHeaIthCareSystem.Repository.Admindoct;

@Service
public class AdmindoctorServ {
	



    @Autowired
    private Admindoct doctorRepository;

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // Get a doctor by ID
    public Doctor getDoctorById(Long id) {
        Optional<Doctor> doctor = doctorRepository.findById(id);
        return doctor.orElseThrow(() -> new IllegalArgumentException("Invalid doctor Id:" + id));
    }

    // Save or update a doctor
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Delete a doctor by ID
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Doctor not found: " + id));
        
        doctorRepository.deleteById(id);
        System.out.println("Deleted doctor with ID: " + id);
    }
    

	public Doctor findByEmail(String email) {
		// TODO Auto-generated method stub
		return doctorRepository.findByEmail(email).orElse(null);
	

}}
