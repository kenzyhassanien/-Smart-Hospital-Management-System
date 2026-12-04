/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import enums.AppointmentStatus;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Lenovo
 */
public class Appointment {
    
    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private AppointmentStatus status;

    public Appointment(String appointmentId, Patient patient, Doctor doctor, LocalDate appointmentDate, LocalTime appointmentTime, AppointmentStatus status) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = AppointmentStatus.BOOKED;
    }
    
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            System.out.println("Appointment ID cannot be empty");
        } else {
            this.appointmentId = appointmentId;
        }
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        if (patient == null) {
            System.out.println("Patient cannot be null");
        } else {
            this.patient = patient;
        }
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        if (doctor == null) {
            System.out.println("Doctor cannot be null");
        } else if (!doctor.isActive()) {
            System.out.println("Doctor is not active");
        } else {
            this.doctor = doctor;
        }
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        if (appointmentDate == null ||
                appointmentDate.isBefore(LocalDate.now())) {

            System.out.println("Invalid appointment date");

        } else {
            this.appointmentDate = appointmentDate;
        }
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        if (appointmentTime == null) {
            System.out.println("Appointment time cannot be null");
        } else {
            this.appointmentTime = appointmentTime;
        }
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        if (status == null) {
            System.out.println("Status cannot be null");
        } else {
            this.status = status;
        }
    }
    
}
