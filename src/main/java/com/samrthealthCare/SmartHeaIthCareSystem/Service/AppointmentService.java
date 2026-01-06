package com.samrthealthCare.SmartHeaIthCareSystem.Service;



import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Appointment;
import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;
import com.samrthealthCare.SmartHeaIthCareSystem.Repository.AppointmentRepository;
import com.samrthealthCare.SmartHeaIthCareSystem.Repository.Admindoct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private Admindoct doctorRepository;

    public Appointment save(Appointment appointment) {
        // Prevent double booking
        boolean isBooked = appointmentRepository.existsByDoctorAndAppointmentDateAndTimeSlot(
                appointment.getDoctor(), appointment.getAppointmentDate(), appointment.getTimeSlot());

        if (isBooked) {
            throw new IllegalStateException("This time slot is already booked.");
        }

        appointment.setStatus("BOOKED");
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getHistory(String patientName) {
        return appointmentRepository.findByPatientName(patientName);
    }

    public Appointment getById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public void cancel(Long id) {
        Appointment appointment = getById(id);
        if (appointment != null) {
            appointment.setStatus("CANCELLED");
            appointmentRepository.save(appointment);
        }
    }

    public void reschedule(Long id, LocalDate newDate, String newTimeSlot) {
        Appointment appointment = getById(id);
        if (appointment != null) {
            boolean isBooked = appointmentRepository.existsByDoctorAndAppointmentDateAndTimeSlot(
                    appointment.getDoctor(), newDate, newTimeSlot);

            if (!isBooked) {
                appointment.setAppointmentDate(newDate);
                appointment.setTimeSlot(newTimeSlot);
                appointment.setStatus("RESCHEDULED");
                appointmentRepository.save(appointment);
            } else {
                throw new IllegalStateException("Slot already taken for reschedule.");
            }
        } else {
            throw new IllegalStateException("Appointment not found.");
        }
    }


    public List<Appointment> getByDoctor(Doctor doctor) {
        return appointmentRepository.findByDoctor(doctor);
    }
    //admin history controller
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
    

    public void delete(Long id) {
        appointmentRepository.deleteById(id);
    }
    
    //doctor view for  updatenotes addnotes 
    public Appointment updateNotesOnly(Appointment appointment) {
        return appointmentRepository.save(appointment); // no validation
    }

}

