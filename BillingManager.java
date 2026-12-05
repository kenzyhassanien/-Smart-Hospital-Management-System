/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import models.Payment;
import java.util.ArrayList;
import models.Invoice;

/**
 *
 * @author Kenzy Hassanen
 */
public class BillingManager {

    private ArrayList<Invoice> invoices;
    private ArrayList<Payment> payments;

    public BillingManager() {
        invoices = new ArrayList<>();
        payments = new ArrayList<>();
    }

    public boolean addInvoice(Invoice invoice) {
        if (invoice == null) {
            return false;
        }

        invoices.add(invoice);
        return true;
    }

    public Invoice getInvoice(String invoiceId) {
        for (Invoice invoice : invoices) {
            if (invoice.getInvoiceId().equals(invoiceId)) {
                return invoice;
            }
        }

        return null;
    }

    public boolean recordPayment(Payment payment) {
        if (payment == null || payment.getInvoice() == null) {
            return false;
        }

        Invoice invoice = getInvoice(payment.getInvoice().getInvoiceId());

        if (invoice == null) {
            return false;
        }

        if (!invoice.addPayment(payment.getAmount())) {
            return false;
        }

        payments.add(payment);
        return true;
    }

    public ArrayList<Payment> getPaymentHistory(String invoiceId) {
        ArrayList<Payment> history = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getInvoice().getInvoiceId().equals(invoiceId)) {
                history.add(payment);
            }
        }

        return history;
    }

    public ArrayList<Payment> getPayments() {
        return payments;
    }
}
