/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog5121p0epart1;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author lucas
 */
public class MessageStorage {

    private static final String PROG5121POEPART1 = "messages.json";

    // Save message to JSON file
    public static void saveMessage(Message msg) {
        JSONArray messagesArray = loadAllMessages();

        JSONObject newMessage = new JSONObject();
        newMessage.put("messageID", msg.getMessageID());
        newMessage.put("recipient", msg.getRecipient());
        newMessage.put("message", msg.getMessage());
        newMessage.put("messageHash", msg.getMessageHash());
        newMessage.put("numMessagesSent", msg.getNumMessagesSent());

        messagesArray.add(newMessage);

        saveToFile(messagesArray);
    }

    // Load all messages from JSON file
    public static JSONArray loadAllMessages() {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader(PROG5121POEPART1)) {
            Object obj = parser.parse(reader);
            return (JSONArray) obj;
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    // Save to file
    private static void saveToFile(JSONArray array) {
        try (FileWriter file = new FileWriter(PROG5121POEPART1)) {
            file.write(array.toJSONString());
            file.flush();
        } catch (IOException e) {
            System.out.println("Error saving to JSON file: " + e.getMessage());
        }
    }

    // Print all messages
    public static String printAllMessages() {
        JSONArray messages = loadAllMessages();
        if (messages.isEmpty()) {
            return "No messages sent yet.";
        }

        String output = "";
        for (int i = 0; i < messages.size(); i++) {
            JSONObject obj = (JSONObject) messages.get(i);
            output += "Message ID: " + obj.get("messageID") + "\n";
            output += "Message Hash: " + obj.get("messageHash") + "\n";
            output += "Recipient: " + obj.get("recipient") + "\n";
            output += "Message: " + obj.get("message");
            output += " ";
        }
        return output;
    }

    public static int getTotalMessages() {
        return loadAllMessages().size();
    }
}