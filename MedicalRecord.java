/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author Kenzy Hassanen
 */
public class MedicalRecord {

    private String recordId;
    private Patient patient;
    private ArrayList<Consultation> consultations;

    public MedicalRecord(String recordId, Patient patient) {
        this.recordId = recordId;
        this.patient = patient;
        this.consultations = new ArrayList<>();
    }

    public String getRecordId() {
        return recordId;
    }

    public Patient getPatient() {
        return patient;
    }

    public ArrayList<Consultation> getConsultations() {
        return consultations;
    }

    public void addConsultation(Consultation consultation) {
        if (consultation == null) {
            System.out.println("Consultation cannot be null");
        } 
        else if (consultation.getAppointment() == null) {
            System.out.println("Consultation must have an appointment");
        } 
        else if (!consultation.getAppointment().getPatient().getPatientId().equals(patient.getPatientId())) {
            System.out.println("Consultation belongs to another patient");
        } 
        else {
            consultations.add(consultation);
        }
    }
}
