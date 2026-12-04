/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

/**
 *
 * @author Lenovo
 */
public class Patient extends Person {
    
    private String patientId;
    private LocalDate dateOfBirth;
    private String emergencyContact;

    public Patient(String patientId, LocalDate dateOfBirth, String emergencyContact, String fullName, String phone, String address) {
        super(fullName, phone, address);
        this.patientId = patientId;
        this.dateOfBirth = dateOfBirth;
        this.emergencyContact = emergencyContact;
    }
    
    public String getPatientId() {
        return patientId;
    }
    
     public String getEmergencyContact() {
        return emergencyContact;
    }
     
     public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setPatientId(String patientId) {
        if (patientId == null || patientId.trim().isEmpty()) {
            System.out.println("Patient ID cannot be empty");
        } else {
            this.patientId = patientId;
        }
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            System.out.println("Invalid date of birth");
        } else {
            this.dateOfBirth = dateOfBirth;
        }
    }


    public void setEmergencyContact(String emergencyContact) {
        if (emergencyContact == null || emergencyContact.trim().isEmpty()) {
            System.out.println("Emergency contact cannot be empty");
        } else {
            this.emergencyContact = emergencyContact;
        }
    }
    
}
