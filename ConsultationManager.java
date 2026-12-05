/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.MedicalRecord;
import models.Consultation;

/**
 *
 * @author Kenzy Hassanen
 */
public class ConsultationManager {

    private ArrayList<MedicalRecord> medicalRecords;

    public ConsultationManager() {
        medicalRecords = new ArrayList<>();
    }

    public void addMedicalRecord(MedicalRecord record) {
        if (record == null) {
            return;
        }

        for (MedicalRecord existingRecord : medicalRecords) {
            if (existingRecord.getPatient().getPatientId().equals(record.getPatient().getPatientId())) {
                return;
            }
        }
        medicalRecords.add(record);
    }

    public MedicalRecord getMedicalRecord(String patientId) {
        for (MedicalRecord record : medicalRecords) {
            if (record.getPatient().getPatientId().equals(patientId)) {
                return record;
            }
        }

        return null;
    }

    public void addConsultation(String patientId, Consultation consultation) {
        MedicalRecord record = getMedicalRecord(patientId);

        if (record != null) {
            record.addConsultation(consultation);
        }
    }

    public ArrayList<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

}
