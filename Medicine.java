/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Kenzy Hassanen
 */
public class Medicine {

    private String medicineId;
    private String medicineName;
    private double price;
    private int quantity;

    public Medicine(String medicineId, String medicineName, double price, int quantity) {
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean setMedicineName(String medicineName) {
        if (medicineName == null || medicineName.trim().isEmpty()) 
            return false;
        
        this.medicineName = medicineName;
        return true;
    }

    public boolean setPrice(double price) {
        if(price<=0)
            return false;
        
        this.price = price;
        return true;
    }

    public boolean setQuantity(int quantity) {
        if(quantity < 0)
            return false;
        
        this.quantity = quantity;
        return true;
    }

}
