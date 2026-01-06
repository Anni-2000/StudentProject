package com.samrthealthCare.SmartHeaIthCareSystem.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Appointment;
import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientName(String patientName);

    List<Appointment> findByDoctor(Doctor doctor);

    boolean existsByDoctorAndAppointmentDateAndTimeSlot(Doctor doctor, LocalDate appointmentDate, String timeSlot);
}


