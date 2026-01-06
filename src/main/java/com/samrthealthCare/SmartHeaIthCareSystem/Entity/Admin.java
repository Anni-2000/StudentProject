package com.samrthealthCare.SmartHeaIthCareSystem.Entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Adminlogintable")
public class Admin {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private  int id;

	private String adminusername;
	private String password;
	
 public Admin(String adminusername, String password) {
		super();
		this.adminusername = adminusername;
		this.password = password;
	}

public Admin() {
	super();
}

public String getAdminusername() {
	return adminusername;
}

public void setAdminusername(String adminusername) {
	this.adminusername = adminusername;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}



}