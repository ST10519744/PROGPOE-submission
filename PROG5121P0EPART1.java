/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog5121p0epart1;
import java.util.Scanner;
 
/**
 * Main class for QuickChat application
 * @author lucas
 */
public class PROG5121P0EPART1 {

    // PART 2 - QuickChat declarations
 
    String options;
    String recipient;
    String messagetext;
    int numMessages;
    int messagesSent = 0;
    int sendChoice;
    String loggedInUser;
    Scanner input = new Scanner(System.in);
 
    public PROG5121P0EPART1(String username) {
        this.loggedInUser = username;
    }
 
    
    // PART 2 - QuickChat Menu

    public void start() {
        System.out.println("Welcome to QuickChat " + loggedInUser);
        boolean userchoice = true;
        while (userchoice) {
            System.out.println("\nChoose an option: (1 - 3)");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
 
            options = input.nextLine();
 
            switch (options) {
                case "1":
                    sendMessages();
                    break;
                case "2":
                    System.out.println(MessageStorage.printAllMessages());
                    break;
                case "3":
                    userchoice = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
 
   
    // PART 2 - Send Messages
  
    public void sendMessages() {
        System.out.print("How many messages would you like to send: ");
        numMessages = input.nextInt();
        input.nextLine(); // clear leftover newline after nextInt()
 
        while (messagesSent < numMessages) {
            System.out.println("Message " + (messagesSent + 1));
            System.out.print("Enter recipient (+27...): ");
            recipient = input.nextLine();
            System.out.print("Enter message: ");
            messagetext = input.nextLine();
 
            if (messagetext.length() > 250) {
                System.out.println("Message too long (max 250 characters)");
                continue;
            }
 
            Message msg = new Message(recipient, messagetext);
            System.out.println(msg.checkRecipientCell());
            System.out.println("Message ID: " + msg.getMessageID());
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("1) Send");
            System.out.println("2) Disregard");
            System.out.println("3) Store");
            sendChoice = input.nextInt();
            input.nextLine(); // clear leftover newline after nextInt()
            System.out.println(msg.sentMessage(sendChoice));
 
            if (sendChoice == 1 || sendChoice == 3) {
                MessageStorage.saveMessage(msg);
                messagesSent++;
            }
        }
 
        System.out.println("Total messages sent: " + MessageStorage.getTotalMessages());
        System.out.println("All Messages");
        System.out.println(MessageStorage.printAllMessages());
    }
 
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
        String username;
        String password;
        String cellphone;
 
        System.out.println("Please enter registration details");
 
       
        System.out.print("Enter username: ");
        username = input.nextLine();
        boolean correctusername = Login.checkUserName(username);
        if (correctusername) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure "
                    + "that your username contains an underscore and is no more than five characters in length.");
        }
 

        System.out.print("Enter password: ");
        password = input.nextLine();
        boolean correctpassword = Login.checkPassword(password);
        if (correctpassword) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure "
                    + "that the password contains at least 8 characters, a capital letter, a number and a special character.");
        }
 
  
        System.out.print("Enter SA cellphone (+27): ");
        cellphone = input.nextLine();
        boolean correctcellphone = Login.checkCellPhone(cellphone);
        if (correctcellphone) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }
 
  
        boolean isRegistered = false;
        if (correctusername && correctpassword && correctcellphone) {
            Login.registerUser(username, password);
            isRegistered = true;
            System.out.println("Registration successfully.");
        } else {
            System.out.println("Registration failed.");
        }
 
        if (!isRegistered) {
            System.out.println("You cannot login because your attempt to register failed.");
            return;
        }
 
        
        System.out.println("Please enter your login details");
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();
        System.out.print("Enter password: ");
        String loginPass = input.nextLine();
        boolean status = Login.loginUser(loginUser, loginPass);
        System.out.println(Login.returnLoginStatus(status, loginUser));
 
        if (!status) {
            return;
        }
 
        PROG5121P0EPART1 quickChat = new PROG5121P0EPART1(loginUser);
        quickChat.start();
    }
    
    
}