package com.samrthealthCare.SmartHeaIthCareSystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.samrthealthCare.SmartHeaIthCareSystem.Entity.Doctor;

@Repository
public interface Admindoct extends JpaRepository<Doctor, Long> {
	  Optional<Doctor> findByEmail(String email);
}
