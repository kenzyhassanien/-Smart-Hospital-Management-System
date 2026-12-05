/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.Medicine;

/**
 *
 * @author Kenzy Hassanen
 */
public class InventoryManager {

    private ArrayList<Medicine> medicines;
    private int lowStockThreshold;

    public InventoryManager() {
        medicines = new ArrayList<>();
    }

    public boolean setLowStockThreshold(int threshold) {
        if (threshold <= 0) {
            return false;
        }

        lowStockThreshold = threshold;
        return true;
    }

    public boolean isLowStock(String medicineId) {
        Medicine medicine = getMedicine(medicineId);

        if (medicine == null) {
            return false;
        }

        return medicine.getQuantity() <= lowStockThreshold;
    }

    public boolean addMedicine(Medicine medicine) {
        if (medicine == null) {
            return false;
        }

        for (Medicine existingMedicine : medicines) {
            if (existingMedicine.getMedicineId().equals(medicine.getMedicineId())) {
                return false;
            }
        }

        medicines.add(medicine);
        return true;
    }

    public Medicine getMedicine(String medicineId) {
        for (Medicine medicine : medicines) {
            if (medicine.getMedicineId().equals(medicineId)) {
                return medicine;
            }
        }

        return null;
    }

    public int getAvailableQuantity(String medicineId) {
        Medicine medicine = getMedicine(medicineId);

        if (medicine == null) {
            return 0;
        }

        return medicine.getQuantity();
    }

    public boolean updateStock(String medicineId, int quantity) {
        Medicine medicine = getMedicine(medicineId);

        if (medicine == null || quantity <= 0) {
            return false;
        }

        return medicine.setQuantity(medicine.getQuantity() + quantity);
    }

    public boolean dispenseMedicine(String medicineId, int quantity) {
        Medicine medicine = getMedicine(medicineId);

        if (medicine == null || quantity <= 0) {
            return false;
        }

        if (medicine.getQuantity() < quantity) {
            return false;
        }

        return medicine.setQuantity(medicine.getQuantity() - quantity);
    }

    public ArrayList<Medicine> getMedicines() {
        return medicines;
    }
}
