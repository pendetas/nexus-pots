/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;


public class LoginManager {
    private static String currentID; // Static field to store the current user ID

    public static boolean authenticate(String id, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(AppPaths.dataFile("txtlogin.txt")))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split the line into parts using the delimiter
                String[] parts = line.split(",");

                if (parts.length < 6) {
                    continue; // Skip invalid or incomplete lines
                }

                String userId = parts[0].trim();
                String userPassword = parts[5].trim();

                if (id.equals(userId) && password.equals(userPassword)) {
                    currentID = id; // Store the current user ID
                    return true;   // Credentials match
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false; // Credentials do not match or an error occurred
    }
    
    public static void navigateUser() {
        if (currentID == null) 
        {
            JOptionPane.showMessageDialog(null, "No user logged in!");
            return;
        }
        String idPrefix = currentID.substring(0, 2).toUpperCase();
        
        if (idPrefix.startsWith("SM")) 
        {
            new SMHomePage().setVisible(true);
            JOptionPane.showMessageDialog(null, "Logged in Successfully as Sales Manager!");
        } 
        else if (idPrefix.startsWith("PM")) 
        {
            new PMHomePage().setVisible(true);
            JOptionPane.showMessageDialog(null, "Logged in Successfully as Purchase Manager!");
            
        } 
        else if (idPrefix.startsWith("IM")) 
        {
            new IMHomePage().setVisible(true);
            JOptionPane.showMessageDialog(null, "Logged in Successfully as Inventory Manager !");
            
        } 
        else if (idPrefix.startsWith("FM")) 
        {
            new FMHomePage().setVisible(true);
            JOptionPane.showMessageDialog(null, "Logged in Successfully as Finance Manager!");
        } 
        else 
        {
            new AMHomePage().setVisible(true);
            JOptionPane.showMessageDialog(null, "Logged in Successfully as Admin Manager!");
        }
    }

    public static String getCurrentID() {
        return currentID; // Getter for current ID
    }
    
}
