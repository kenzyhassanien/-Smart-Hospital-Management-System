/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

/**
 *
 * @author Kenzy Hassanen
 */
public class Payment {

    private String paymentId;
    private double amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private Invoice invoice;

    public Payment(String paymentId, double amount, LocalDate paymentDate, String paymentMethod, Invoice invoice) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.invoice = invoice;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Invoice getInvoice() {
        return invoice;
    }
}
