/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.Patient;

/**
 *
 * @author Lenovo
 */
public class PatientManager {
    
    private ArrayList<Patient> patients;

    public PatientManager(ArrayList patients) {
        this.patients = patients;
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }
    
    public void addPatient(Patient patient) {

        if (patient == null) {
            System.out.println("Patient cannot be null");
            return;
        }

        if (findPatientById(patient.getPatientId()) != null) {
            System.out.println("Patient ID already exists");
            return;
        }

        patients.add(patient);
        System.out.println("Patient added successfully");
    }
    
    public Patient findPatientById(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equals(patientId)) {
                return patient;
            }
        }

        return null;
    }
    
    public void deletePatient(String patientId) {

        Patient patient = findPatientById(patientId);

        if (patient == null) {
            System.out.println("Patient not found");
            return;
        }

        patients.remove(patient);
        System.out.println("Patient deleted successfully");
    }
    
}
