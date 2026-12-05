/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Kenzy Hassanen
 */
public class Consultation {

    private String consultationId;
    private Appointment appointment;

    private String symptoms;
    private String bloodPressure;
    private int heartRate;
    private double temperature;
    private int oxygenLevel;

    private String diagnosis;
    private String notes;

    private boolean completed;

    public Consultation(String consultationId, Appointment appointment,
            String symptoms, String bloodPressure, int heartRate,
            double temperature, int oxygenLevel, String diagnosis,
            String notes) {

        this.consultationId = consultationId;
        this.appointment = appointment;
        this.symptoms = symptoms;
        this.bloodPressure = bloodPressure;
        this.heartRate = heartRate;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
        this.diagnosis = diagnosis;
        this.notes = notes;

        this.completed = false;
    }

    public String getConsultationId() {
        return consultationId;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getOxygenLevel() {
        return oxygenLevel;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setConsultationId(String consultationId) {
        if (consultationId == null || consultationId.trim().isEmpty()) {
            System.out.println("Consultation ID cannot be empty");
        } else {
            this.consultationId = consultationId;
        }
    }

    public void setAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("Appointment cannot be null");
        } else {
            this.appointment = appointment;
        }
    }

    public void setSymptoms(String symptoms) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            System.out.println("Symptoms cannot be empty");
        } else {
            this.symptoms = symptoms;
        }
    }

    public void setBloodPressure(String bloodPressure) {
        if (bloodPressure == null || bloodPressure.trim().isEmpty()) {
            System.out.println("Blood pressure cannot be empty");
        } else {
            this.bloodPressure = bloodPressure;
        }
    }

    public void setHeartRate(int heartRate) {
        if (heartRate <= 0) {
            System.out.println("Heart rate must be positive");
        } else {
            this.heartRate = heartRate;
        }
    }

    public void setTemperature(double temperature) {
        if (temperature <= 0) {
            System.out.println("Temperature must be positive");
        } else {
            this.temperature = temperature;
        }
    }

    public void setOxygenLevel(int oxygenLevel) {
        if (oxygenLevel <= 0 || oxygenLevel > 100) {
            System.out.println("Oxygen level must be between 1 and 100");
        } else {
            this.oxygenLevel = oxygenLevel;
        }
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis == null || diagnosis.trim().isEmpty()) {
            System.out.println("Diagnosis cannot be empty");
        } else {
            this.diagnosis = diagnosis;
        }
    }

    public void setNotes(String notes) {
      this.notes = notes;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
