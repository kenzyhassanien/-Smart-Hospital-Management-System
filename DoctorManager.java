/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.Doctor;

/**
 *
 * @author Lenovo
 */
public class DoctorManager {
    
        private ArrayList<Doctor> doctors;

    public DoctorManager(ArrayList<Doctor> doctors) {
        this.doctors = doctors;
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }
   
     public void addDoctor(Doctor doctor) {

        if (doctor == null) {
            System.out.println("Doctor cannot be null");
            return;
        }

        if (findDoctorById(doctor.getDoctorId()) != null) {
            System.out.println("Doctor ID already exists");
            return;
        }

        doctors.add(doctor);
        System.out.println("Doctor added successfully");
    }
     
     public Doctor findDoctorById(String doctorId) {

        for (Doctor doctor : doctors) {

            if (doctor.getDoctorId().equals(doctorId)) {
                return doctor;
            }
        }

        return null;
    }
     
     public void deleteDoctor(String doctorId) {

        Doctor doctor = findDoctorById(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found");
            return;
        }

        doctors.remove(doctor);
        System.out.println("Doctor deleted successfully");
    }
     
     public ArrayList<Doctor> getActiveDoctors() {

        ArrayList<Doctor> activeDoctors = new ArrayList<>();

        for (Doctor doctor : doctors) {

            if (doctor.isActive()) {
                activeDoctors.add(doctor);
            }
        }
        
        return activeDoctors;
    }
     
    
}
