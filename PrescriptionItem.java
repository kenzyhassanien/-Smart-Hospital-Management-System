/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Kenzy Hassanen
 */
public class PrescriptionItem {

    private Medicine medicine;
    private int quantity;
    private String dosage;
    private String instructions;
    private String frequency;
    private String duration;

    public PrescriptionItem(Medicine medicine, int quantity, String dosage,
            String frequency, String duration, String instructions) {
        this.medicine = medicine;
        this.quantity = quantity;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
        this.instructions = instructions;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDosage() {
        return dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public String getDuration() {
        return duration;
    }

    public String getInstructions() {
        return instructions;
    }

    public boolean setMedicine(Medicine medicine) {
        if (medicine == null) {
            return false;
        }

        this.medicine = medicine;
        return true;
    }

    public boolean setQuantity(int quantity) {
        if (quantity <= 0) {
            return false;
        }

        this.quantity = quantity;
        return true;
    }

    public boolean setDosage(String dosage) {
        if (dosage == null || dosage.trim().isEmpty()) {
            return false;
        }

        this.dosage = dosage;
        return true;
    }

    public boolean setFrequency(String frequency) {
        if (frequency == null || frequency.trim().isEmpty()) {
            return false;
        }

        this.frequency = frequency;
        return true;
    }

    public boolean setDuration(String duration) {
        if (duration == null || duration.trim().isEmpty()) {
            return false;
        }

        this.duration = duration;
        return true;
    }

    public boolean setInstructions(String instructions) {
        if (instructions == null || instructions.trim().isEmpty()) {
            return false;
        }

        this.instructions = instructions;
        return true;
    }

}
