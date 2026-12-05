/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import enums.AppointmentStatus;
import java.time.LocalTime;
import java.util.ArrayList;
import models.Appointment;
import models.Doctor;

/**
 *
 * @author Lenovo
 */
public class AppointmentManager {
    
     private ArrayList<Appointment> appointments;

    public AppointmentManager(ArrayList<Appointment> appointments) {
        this.appointments = appointments;
    }

   

    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }
    
     
    public void addAppointment(Appointment appointment) {

        if (appointment == null) {
            System.out.println("Appointment cannot be null");
            return;
        }

        if (findAppointmentById(appointment.getAppointmentId()) != null) {
            System.out.println("Appointment ID already exists");
            return;
        }

        if (!appointment.getDoctor().isActive()) {
            System.out.println("Doctor is not active");
            return;
        }

        if (!isDoctorAvailable(appointment)) {
            System.out.println("Doctor is not available at this time");
            return;
        }

        appointments.add(appointment);
        System.out.println("Appointment added successfully");
    }
    
    
      public Appointment findAppointmentById(String appointmentId) {

        for (Appointment appointment : appointments) {

            if (appointment.getAppointmentId().equals(appointmentId)) {
                return appointment;
            }
        }

        return null;
    }
    
      
      public void cancelAppointment(String appointmentId) {

        Appointment appointment = findAppointmentById(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found");
            return;
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            System.out.println("Appointment is already cancelled");
            return;
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        System.out.println("Appointment cancelled successfully");
    }
      
          public boolean isDoctorAvailable(Appointment newAppointment) {

        LocalTime newStart = newAppointment.getAppointmentTime();

        LocalTime newEnd = newStart.plusMinutes(newAppointment.getDoctor().getAppointmentDuration());

        for (Appointment existingAppointment : appointments) {

            if (existingAppointment.getDoctor().getDoctorId().equals(newAppointment.getDoctor().getDoctorId())&& existingAppointment.getAppointmentDate().equals(newAppointment.getAppointmentDate())) {

                if (existingAppointment.getStatus() == AppointmentStatus.CANCELLED|| existingAppointment.getStatus() == AppointmentStatus.COMPLETED|| existingAppointment.getStatus() == AppointmentStatus.NO_SHOW) {continue;}

                LocalTime existingStart = existingAppointment.getAppointmentTime();

                LocalTime existingEnd = existingStart.plusMinutes(
                        existingAppointment.getDoctor().getAppointmentDuration()
                );

                if (newStart.isBefore(existingEnd)
                        && existingStart.isBefore(newEnd)) {

                    return false;
                }
            }
        }

        return true;
    }
}
