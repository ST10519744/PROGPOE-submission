/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog5121p0epart1;

import java.util.Random;

/**
 *
 * @author lucas
 */
public class Message {

    String messageID;
    int numMessagesSent;
    String recipient;
    String message;
    String messageHash;

    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.numMessagesSent = 0; // will be set later when saving
        this.messageHash = createMessageHash();
    }

    // Generate a random 10-digit message ID
    String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // Check message ID is not more than 10 characters
    boolean checkMessageID() {
        return messageID.length() == 10;
    }

    // Check recipient cell number
    String checkRecipientCell() {
        if (recipient.startsWith("+") && recipient.length() <= 15) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Create message hash
    String createMessageHash() {
        String[] words = message.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String idPart = messageID.substring(0, 2);
        String hash = idPart + ":" + numMessagesSent + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // Let user choose to send, store or disregard the message
    public String sentMessage(int choice) {
        if (choice == 1) {
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            return "Message successfully stored.";
        } else {
            return "Invalid option.";
        }
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public int getNumMessagesSent() {
        return numMessagesSent;
    }
}