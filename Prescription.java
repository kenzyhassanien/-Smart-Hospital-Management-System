/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author Kenzy Hassanen
 */
public class Prescription {

    private ArrayList<PrescriptionItem> items;

    public Prescription() {
        items = new ArrayList<>();
    }

    public ArrayList<PrescriptionItem> getItems() {
        return new ArrayList<>(items);
    }

    public boolean addItem(PrescriptionItem item) {
        if (item == null) {
            return false;
        }

        items.add(item);
        return true;
    }
}
