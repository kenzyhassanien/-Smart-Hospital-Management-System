/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.*;
import enums.AppointmentStatus;
import java.time.LocalDate;

/**
 *
 * @author Kenzy Hassanen
 */
public class ReportManager {

    private PatientManager patientManager;
    private AppointmentManager appointmentManager;
    private ConsultationManager consultationManager;
    private InventoryManager inventoryManager;
    private BillingManager billingManager;
    private DoctorManager doctorManager;
    private ArrayList<String> recentActivities;

    public ReportManager(PatientManager patientManager, AppointmentManager appointmentManager, ConsultationManager consultationManager, InventoryManager inventoryManager, BillingManager billingManager, DoctorManager doctorManager) {
        this.patientManager = patientManager;
        this.appointmentManager = appointmentManager;
        this.consultationManager = consultationManager;
        this.inventoryManager = inventoryManager;
        this.billingManager = billingManager;
        this.doctorManager = doctorManager;
        this.recentActivities = new ArrayList<>();
    }

    public int getTotalPatients() {
        return patientManager.getPatients().size();
    }

    public int getTodayAppointments() {
        int count = 0;

        for (Appointment appointment : appointmentManager.getAppointments()) {
            if (appointment.getAppointmentDate().equals(LocalDate.now())) {
                count++;
            }
        }

        return count;
    }

    public int getWaitingPatients() {
        int count = 0;

        for (Appointment appointment : appointmentManager.getAppointments()) {
            if (appointment.getAppointmentDate().equals(LocalDate.now()) && appointment.getStatus() == AppointmentStatus.CHECKED_IN) {
                count++;
            }
        }

        return count;
    }

    public int getCompletedConsultations() {
        int count = 0;

        for (MedicalRecord record : consultationManager.getMedicalRecords()) {
            for (Consultation consultation : record.getConsultations()) {
                if (consultation.isCompleted()) {
                    count++;
                }
            }
        }

        return count;
    }

    public int getCancelledAppointments() {
        int count = 0;

        for (Appointment appointment : appointmentManager.getAppointments()) {
            if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
                count++;
            }
        }

        return count;
    }

    public double getTotalRevenue() {
        double revenue = 0;

        for (Payment payment : billingManager.getPayments()) {
            revenue += payment.getAmount();
        }

        return revenue;
    }

    public double getRevenueByDate(LocalDate date) {
        double revenue = 0;

        for (Payment payment : billingManager.getPayments()) {
            if (payment.getPaymentDate().equals(date)) {
                revenue += payment.getAmount();
            }
        }

        return revenue;
    }

    public ArrayList<Medicine> getLowStockMedicines() {
        ArrayList<Medicine> lowStockMedicines = new ArrayList<>();

        for (Medicine medicine : inventoryManager.getMedicines()) {
            if (inventoryManager.isLowStock(medicine.getMedicineId())) {
                lowStockMedicines.add(medicine);
            }
        }

        return lowStockMedicines;
    }

    public ArrayList<Doctor> getDoctorSchedules() {
        ArrayList<Doctor> doctors = new ArrayList<>();

        for (Doctor doctor : doctorManager.getDoctors()) {
            if (doctor.isActive()) {
                doctors.add(doctor);
            }
        }

        return doctors;
    }

    public void addRecentActivity(String activity) {
        if (activity == null || activity.trim().isEmpty()) {
            return;
        }

        recentActivities.add(activity);
    }

    public ArrayList<String> getRecentActivities() {
        return recentActivities;
    }
}
