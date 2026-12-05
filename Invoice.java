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
public class Invoice {

    private String invoiceId;
    private ArrayList<InvoiceItem> items;
    private double discount;
    private double amountPaid;

    public Invoice(String invoiceId) {
        this.invoiceId = invoiceId;
        items = new ArrayList<>();
    }

   

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public ArrayList<InvoiceItem> getItems() {
        return new ArrayList<>(items);
    }

    public boolean addItem(InvoiceItem item) {
        if (item == null) {
            return false;
        }

        items.add(item);
        return true;
    }

    public double calculateSubtotal() {
        double subtotal = 0;

        for (InvoiceItem item : items) {
            subtotal += item.getAmount();
        }

        return subtotal;
    }

    public boolean setDiscount(double discount) {
        if (discount < 0 || discount > calculateSubtotal()) {
            return false;
        }

        this.discount = discount;
        return true;
    }

    public double calculateTotal() {
        return calculateSubtotal() - discount;
    }

    public double calculateRemainingBalance() {
        return calculateTotal() - amountPaid;
    }

    public boolean addPayment(double amount) {
        if (amount <= 0 || amount > calculateRemainingBalance()) {
            return false;
        }

        amountPaid += amount;
        return true;
    }
}
