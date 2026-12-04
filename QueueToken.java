/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import enums.QueueStatus;
import java.time.LocalDateTime;

/**
 *
 * @author Lenovo
 */
public class QueueToken {
    
    private String tokenId;
    private Appointment appointment;
    private int queueNumber;
    private QueueStatus status;
    private LocalDateTime createdAt;

    public QueueToken(String tokenId, Appointment appointment, int queueNumber, QueueStatus status, LocalDateTime createdAt) {
        this.tokenId = tokenId;
        this.appointment = appointment;
        this.queueNumber = queueNumber;
        this.status = QueueStatus.WAITING;
        this.createdAt = LocalDateTime.now();
    }

    public String getTokenId() {
        return tokenId;
    }

    public void setTokenId(String tokenId) {
        if (tokenId == null || tokenId.trim().isEmpty()) {
            System.out.println("Token ID cannot be empty");
        } else {
            this.tokenId = tokenId;
        }
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("Appointment cannot be null");
        } else {
            this.appointment = appointment;
        }
    }

    public int getQueueNumber() {
        return queueNumber;
    }

    public void setQueueNumber(int queueNumber) {
        if (queueNumber <= 0) {
            System.out.println("Queue number must be greater than zero");
        } else {
            this.queueNumber = queueNumber;
        }
    }

    public QueueStatus getStatus() {
        return status;
    }

    public void setStatus(QueueStatus status) {
        if (status == null) {
            System.out.println("Status cannot be null");
        } else {
            this.status = status;
        }
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

  
    
}
