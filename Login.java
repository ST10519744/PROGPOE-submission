/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog5121p0epart1;
/**
 *
 * @author lucas
 */
public class Login {

    private static String registeredUsername;
    private static String registeredPassword;

    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPassword(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") && 
               password.matches(".*[0-9].*") && 
               password.matches(".*[!@#$%^&*].*");
    }

    public static boolean checkCellPhone(String cellphone) {
        return cellphone.startsWith("+27") && cellphone.length() <= 12;
    }

    public static void registerUser(String username, String password) {
        registeredUsername = username;
        registeredPassword = password;
    }

    public static boolean loginUser(String username, String password) {
        return username.equals(registeredUsername) && password.equals(registeredPassword);
    }

    public static String returnLoginStatus(boolean loginStatus, String username) {
        if (loginStatus) {
            return "Welcome " + username + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}