/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lenovo
 */
public class Doctor extends Person {
    
    private String doctorId;
    private Department department;
    private String specialty;
    private String workingHours;
    private int appointmentDuration;
    private double consultationFee;
    private boolean active;

    public Doctor(String doctorId, Department department, String specialty, String workingHours, int appointmentDuration, double consultationFee, boolean active, String fullName, String phone, String address) {
        super(fullName, phone, address);
        this.doctorId = doctorId;
        this.department = department;
        this.specialty = specialty;
        this.workingHours = workingHours;
        this.appointmentDuration = appointmentDuration;
        this.consultationFee = consultationFee;
        this.active = active;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public Department getDepartment() {
        return department;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public int getAppointmentDuration() {
        return appointmentDuration;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public boolean isActive() {
        return active;
    }

    public void setDoctorId(String doctorId) {
        if (doctorId == null || doctorId.trim().isEmpty()) {
            System.out.println("Doctor ID cannot be empty");
        } else {
            this.doctorId = doctorId;
        }
    }

    public void setDepartment(Department department) {
        if (department == null) {
            System.out.println("Department cannot be null");
        } else {
            this.department = department;
        }
    }

    public void setSpecialty(String specialty) {
        if (specialty == null || specialty.trim().isEmpty()) {
            System.out.println("Specialty cannot be empty");
        } else {
            this.specialty = specialty;
        }
    }


    public void setWorkingHours(String workingHours) {
        if (workingHours == null || workingHours.trim().isEmpty()) {
            System.out.println("Working hours cannot be empty");
        } else {
            this.workingHours = workingHours;
        }
    }

    public void setAppointmentDuration(int appointmentDuration) {
        if (appointmentDuration <= 0) {
            System.out.println("Appointment duration must be positive");
        } else {
            this.appointmentDuration = appointmentDuration;
        }
    }


    public void setConsultationFee(double consultationFee) {
        if (consultationFee < 0) {
            System.out.println("Consultation fee cannot be negative");
        } else {
            this.consultationFee = consultationFee;
        }
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
