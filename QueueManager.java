/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import enums.QueueStatus;
import java.util.ArrayList;
import models.QueueToken;

/**
 *
 * @author Lenovo
 */
public class QueueManager {
    
    private ArrayList<QueueToken> queueTokens;

    public QueueManager(ArrayList<QueueToken> queueTokens) {
        this.queueTokens = queueTokens;
    }

    public ArrayList<QueueToken> getQueueTokens() {
        return queueTokens;
    }
    
    public void addQueueToken(QueueToken token) {

        if (token == null) {
            System.out.println("Queue token cannot be null");
            return;
        }

        if (findTokenById(token.getTokenId()) != null) {
            System.out.println("Token ID already exists");
            return;
        }

        queueTokens.add(token);
        System.out.println("Queue token added successfully");
    }
    
        public QueueToken findTokenById(String tokenId) {

        for (QueueToken token : queueTokens) {

            if (token.getTokenId().equals(tokenId)) {
                return token;
            }
        }

        return null;
    }
        
            public QueueToken callNextPatient() {

        for (QueueToken token : queueTokens) {

            if (token.getStatus() == QueueStatus.WAITING) {

                token.setStatus(QueueStatus.CALLED);

                return token;
            }
        }

        System.out.println("No patients are waiting");
        return null;
    }
            
        public void completeQueueToken(String tokenId) {

        QueueToken token = findTokenById(tokenId);

        if (token == null) {
            System.out.println("Queue token not found");
            return;
        }

        token.setStatus(QueueStatus.COMPLETED);

        System.out.println("Patient completed the consultation");
    }        
    
}
