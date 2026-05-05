
package myproject;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;



public class FileManager implements FileOperation, PMFileOperation {
    
    
    
   private String filePath = AppPaths.dataFile("purchaserequisition.txt");
     
    @Override
    public void addRecord(PurchaseRequisition pr) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            writer.write(pr.getPrId() + "," + pr.getItemId() + "," + pr.getItemName() + "," +
                    pr.getSupplierId() + "," + pr.getSupplierName() + "," + pr.getQuantity() + "," +
                    pr.getPrice() + "," + pr.getRole() + "," + dateFormat.format(pr.getDate()));
            writer.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error writing to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   
    @Override
    public void deleteRecord(int selectedRow, DefaultTableModel tableModel) {
       try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        ArrayList<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line); // Store each line in the list
        }

        // Ensure the selectedRow is within bounds
        if (selectedRow >= 0 && selectedRow < lines.size()) {
            lines.remove(selectedRow); // Remove the line from the ArrayList
        }

        // Write the updated lines back to the file
        try (FileWriter writer = new FileWriter(filePath)) {
            for (String updatedLine : lines) {
                writer.write(updatedLine + "\n"); // Write each line to the file
            }
        }

        // Remove the row from the table model if the row is still valid
        if (selectedRow >= 0 && selectedRow < tableModel.getRowCount()) {
            tableModel.removeRow(selectedRow); // Update the JTable after the file is updated
        }

    } catch (IOException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error reading or writing to file.");
    }
    }
    
    @Override
    public void updateRecord(int selectedRow, String itemid, int quantity, double price, String date) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            ArrayList<String> lines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line); // Store each line in the list
            }

            // Ensure the row index is valid
            if (selectedRow >= 0 && selectedRow < lines.size()) {
                String[] objects = lines.get(selectedRow).split(","); // Split the line into columns
                objects[1] = itemid; // Update ITEM ID
                objects[5] = String.valueOf(quantity); // Update QUANTITY
                objects[6] = String.valueOf(price); // Update PRICE
                objects[8] = date; // Update DATE
                lines.set(selectedRow, String.join(",", objects)); // Join the updated columns back into a single line

                // Write the updated data back to the text file
                try (FileWriter writer = new FileWriter(filePath)) {
                    for (String updatedLine : lines) {
                        writer.write(updatedLine + "\n"); // Write each line back to the file
                    }
                }
                JOptionPane.showMessageDialog(null, "Data updated successfully!");
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error reading or writing to file.");
        }
    }

   @Override
   public void addRecordPM(PurchaseRequisition pr){
        try (PrintWriter output = new PrintWriter(new FileWriter(filePath, true))) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            // Write data to the file
            output.println(pr.getPrId() + "," + pr.getItemId() + "," + pr.getItemName() + "," +
                    pr.getSupplierId() + "," + pr.getSupplierName() + "," + pr.getQuantity() + "," +
                    pr.getPrice() + "," + pr.getRole() + "," + dateFormat.format(pr.getDate()));
            output.flush();
        } catch (IOException e) {
           handleError(e);
        }
   }
   
   @Override
   public void updateRecordPM(int selectedRow, String itemid, int quantity, double price, String date){
       try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                ArrayList<String> lines = new ArrayList<>();
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line); // Store all file lines into the ArrayList
                }

                // Update the corresponding line in the ArrayList
                String[] objects = lines.get(selectedRow).split(","); // Split the line into columns
                objects[1] = itemid; // Update ITEM ID
                objects[5] = String.valueOf(quantity); // Update QUANTITY
                objects[6] = String.valueOf(price); // Update PRICE
                objects[8] = date; // Update DATE
                lines.set(selectedRow, String.join(",", objects)); // Join the updated columns back into a single line

                // Write the updated data back to the text file
                try (FileWriter writer = new FileWriter(filePath)) {
                    for (String updatedLine : lines) {
                        writer.write(updatedLine + "\n"); // Write each line back to the file
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error reading or writing to file.");
            }
   }
   
   @Override
   public void deleteRecordPM(int selectedRow, DefaultTableModel tableModel){
       try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                ArrayList<String> lines = new ArrayList<>();
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line); // Store each line in the list
                }

                lines.remove(selectedRow); // This removes the line from the ArrayList

                // Write the updated lines back to the file
                try (FileWriter writer = new FileWriter(filePath)) {
                    for (String updatedLine : lines) {
                        writer.write(updatedLine + "\n"); // Write each line to the file
                    }
                }

                // Remove the row from the table model
                tableModel.removeRow(selectedRow); // This updates the JTable

                JOptionPane.showMessageDialog(null, "Row deleted successfully!");

            } catch (IOException e) {
                e.printStackTrace();
                // Handle the exception, e.g., display an error message to the user
                JOptionPane.showMessageDialog(null, "Error reading or writing to file.");
            }
   }
 
   
    // Method to load data from file and display in the table
    public List<PurchaseRequisition> loadPRData(DefaultTableModel tblModel) {
        List<PurchaseRequisition> requisitions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");
                if (data.length == 9) {
                    // Parse the date
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    Date date = dateFormat.parse(data[8]);

                    // Create a PurchaseRequisition object
                    PurchaseRequisition pr = new PurchaseRequisition(
                            data[0], data[1], data[2], data[3], data[4], 
                            Integer.parseInt(data[5]), Double.parseDouble(data[6]), 
                            data[7], date
                    );

                    // Add to list
                    requisitions.add(pr);

                    // Add row to the table
                    Object[] row = {pr.getPrId(), pr.getItemId(), pr.getItemName(), pr.getSupplierId(),
                            pr.getSupplierName(), pr.getQuantity(), pr.getPrice(), pr.getRole(), dateFormat.format(pr.getDate())};
                    tblModel.addRow(row);
                }
            }
        } catch (IOException | java.text.ParseException e) {
            JOptionPane.showMessageDialog(null, "Error reading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        return requisitions;
    }
    //WRITE PURCHASE REQUISITION INTO TEXTFILE
  
   //public void savePRData(PurchaseRequisition pr) {
     //   try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
       //     SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         //   writer.write(pr.getPrId() + "," + pr.getItemId() + "," + pr.getItemName() + "," +
           //         pr.getSupplierId() + "," + pr.getSupplierName() + "," + pr.getQuantity() + "," +
             //       pr.getPrice() + "," + pr.getRole() + "," + dateFormat.format(pr.getDate()));
            //writer.newLine();
        //} catch (IOException e) {
            //JOptionPane.showMessageDialog(null, "Error writing to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        //}
    //}
   
   //DELETE PURCHASE REQUISITION ROW AND TEXTFFILE
  
   private void handleError (IOException e){
        System.err.println("an error occured:"+ e.getMessage());
    }
    
    
    
   public void loadTableData(JTable PRtable) {
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        DefaultTableModel model = (DefaultTableModel) PRtable.getModel();
        model.setRowCount(0); // Clear the table
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            model.addRow(data); // Add rows to the table
        }
    } catch (IOException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading table data.");
    }
}

   
 
}

   
   
   

   
   
  
 

