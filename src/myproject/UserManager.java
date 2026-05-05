package myproject;

import java.io.FileWriter;
import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class UserManager {
    private String filePath;
    
    public UserManager(String filePath) {
        this.filePath = filePath;
    }
    
    public void saveUser(User user) {
        try (FileWriter writer = new FileWriter(AppPaths.dataFile("txtlogin.txt"), true)) {
            writer.write(user.toTxt());
            writer.write(System.lineSeparator());
        }catch (Exception e) {}
    }
    
    public static void DeleteUser(String filePath, int rowToDelete) {
        File inputFile = new File(filePath);
        File tempFile = new File("Deltemp.txt");
        try (
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
    )   {
        String currentLine;
        int lineNumber = 0;

        // Read each line from the original file
        while ((currentLine = reader.readLine()) != null) {
            // Write only the lines that don't match the line to delete
            if (lineNumber != rowToDelete) {
                writer.write(currentLine);
                writer.newLine();
            }
            lineNumber++;
        }
        } catch (Exception e) {}

        // Delete the original file
        if (inputFile.delete()) {
            // Rename the temp file to the original file name
            tempFile.renameTo(inputFile);
        }
        }    
  
    // Method to update a specific line in the file
    public void updateLine(int index, String updatedLine) {
        
        File inputFile = new File(filePath);
        File tempFile = new File("Updtemp.txt");
        try (
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
    )   {
        String currentLine;
        int lineNumber = 0;

        // Read each line from the original file
        while ((currentLine = reader.readLine()) != null) {
            // Write only the lines that don't match the line to delete
            if (lineNumber == index) {
                writer.write(updatedLine);
            }
            else {
                writer.write(currentLine);
            }
            writer.newLine();
            lineNumber++;
        }
        } catch (Exception e) {}

        // Delete the original file
        if (inputFile.delete()) {
            // Rename the temp file to the original file name
            tempFile.renameTo(inputFile);
        }       
}
}

class User {
    private String Id;
    private String FirstName;
    private String LastName;
    private String Address;
    private String ContactNo;
    private String Password;

    public User() {
    }
    
    public User(String Id, String FirstName, String LastName, String Address, String ContactNo, String Password) {
        this.Id = Id;
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Address = Address;
        this.ContactNo = ContactNo;
        this.Password = Password;
    }
    
    public String getId() {
        return Id;
    }

    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() {
        return LastName;
    }

    public String getAddress() {
        return Address;
    }

    public String getContactNo() {
        return ContactNo;
    }

    public String getPassword() {
        return Password;
    }
    
    public String toTxt() {
        return Id + "," + FirstName + "," + LastName + "," + Address + "," + ContactNo + "," + Password;
    }
}

// mau buat biar pas milih data di Jtable dia bakal muncul di text field. (buat update user) 
class DisplayUserData {
    private static List<String[]> loadData() {
        List<String[]> dataList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(AppPaths.dataFile("txtlogin.txt")))) {
            String line;
            // Read each line from the file
            while ((line = br.readLine()) != null) {
                // Split the line by commas
                String[] data = line.split(",");
                dataList.add(data);
            }
        } catch (Exception e) {}
        return dataList;
    }
}