/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author Project Contributor
 */
public class ItemManagement extends javax.swing.JFrame {

    private final DefaultTableModel tableModel;
    private int lastItemId = 0;
    public ItemManagement() {
        initComponents();
        tableModel = new DefaultTableModel(new Object[]{"Item ID", "Item Name", "Supplier ID", "Supplier Name", "Quantity", "Status"}, 0);       
        jTable1.setModel (tableModel);
        loadTableFromFile();
        loadSuppliers();
    }
    
    
    
    
    
    
    
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtQuantity = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnadd = new javax.swing.JButton();
        btnupdate = new javax.swing.JButton();
        txtItemName = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        btnSearch = new javax.swing.JButton();
        txtsearch = new javax.swing.JTextField();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Item Name", "Supplier ID", "Supplier Name", "Quantity", "Status"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 170, 840, 220));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Supplier :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 400, -1, -1));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Quantity :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 400, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Item Name :");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 400, -1, -1));

        txtQuantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQuantityActionPerformed(evt);
            }
        });
        jPanel1.add(txtQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 430, 210, 30));

        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        jPanel1.add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 490, 140, 30));

        btnadd.setText("Add");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });
        jPanel1.add(btnadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 490, 140, 30));

        btnupdate.setText("Update");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });
        jPanel1.add(btnupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 490, 140, 30));

        txtItemName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtItemNameActionPerformed(evt);
            }
        });
        jPanel1.add(txtItemName, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 430, 210, 30));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 430, 210, 30));

        btnSearch.setText("Search by Item ID");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        jPanel1.add(btnSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 130, -1, 30));

        txtsearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsearchActionPerformed(evt);
            }
        });
        jPanel1.add(txtsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 130, 130, 30));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane.setPreferredSize(new java.awt.Dimension(340, 333));
        Sidepane.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBackground(new java.awt.Color(255, 204, 0));
        jButton10.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton10.setText("Item Entry");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 250, 340, -1));

        jButton11.setBackground(new java.awt.Color(255, 0, 51));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Log Out/Switch User");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 310, 340, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("Supplier Entry");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 220, 340, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("MANAGER");
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, -1, -1));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("INVENTORY");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, -1, -1));

        Sidepane.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jButton7.setBackground(new java.awt.Color(255, 204, 0));
        jButton7.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton7.setText("Update Item Stock");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 280, 340, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 440, 380, 180));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));
        Sidepane.getAccessibleContext().setAccessibleName("");

        jPanel2.setBackground(new java.awt.Color(255, 204, 51));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel5.setText("Item Entry");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(379, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(373, 373, 373))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jLabel5)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 572, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 
    
    
    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int selectedRow = jTable1.getSelectedRow(); // Get the selected row index
        if (selectedRow != -1) { // Ensure a row is selected
            // Populate fields from the table row
            txtItemName.setText(jTable1.getValueAt(selectedRow, 1).toString()); // Item Name
            txtQuantity.setText(jTable1.getValueAt(selectedRow, 4).toString()); // Quantity
            jComboBox1.setSelectedItem(jTable1.getValueAt(selectedRow, 3).toString()); // Supplier from combo box
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void txtQuantityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQuantityActionPerformed
            
    }//GEN-LAST:event_txtQuantityActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.removeRow(selectedRow); // Remove from table

        saveTableToFile(); // Save changes to file

        JOptionPane.showMessageDialog(this, "Item deleted successfully!");
    }//GEN-LAST:event_btndeleteActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        
        // Ensure required fields are not empty
        if (txtItemName.getText().isEmpty() || txtQuantity.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        // Generate new Item ID
        int newItemIdNumeric = ++lastItemId;
        String newItemId = String.format("I%03d", newItemIdNumeric);

        // Get Supplier Name and ID from combo box
        String supplierInfo = jComboBox1.getSelectedItem().toString(); // Example: "John (S002)"
        String supplierId = supplierInfo.substring(supplierInfo.indexOf("(") + 1, supplierInfo.indexOf(")")); // Extract ID
        String supplierName = supplierInfo.substring(0, supplierInfo.indexOf(" (")); // Extract Name

        // Retrieve other data from fields
        String itemName = txtItemName.getText();
        String quantity = txtQuantity.getText();
                
                
        ItemVariables newItem = new ItemVariables( newItemId, itemName, supplierId, supplierName, quantity);
        ItemDetails itemDetails = newItem.getItemDetails();
        
        String itemIdFromDetails = itemDetails.getItemId();
        String itemNameFromDetails = itemDetails.getItemName();
        String itemStatusFromDetails = itemDetails.getStatus();
        String SupplierIdFromDetails = itemDetails.getSupplierId();
        String SupplierNameFromDetails = itemDetails.getSupplierName();
        String QuantityFromDetails = itemDetails.getQuantity();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.addRow(new Object[]{
            itemIdFromDetails, 
            itemNameFromDetails, 
            SupplierIdFromDetails,
            SupplierNameFromDetails, 
            QuantityFromDetails, 
            itemStatusFromDetails
    });
        
         saveTableToFile();

        JOptionPane.showMessageDialog(this, "Item added successfully!");
    }//GEN-LAST:event_btnaddActionPerformed

    private void txtItemNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtItemNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtItemNameActionPerformed

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to update.");
            return;
        }

        // Ensure required fields are not empty
        if (txtItemName.getText().isEmpty() || txtQuantity.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        // Get updated fields
        String newItemName = txtItemName.getText(); // New Item Name
        String newQuantity = txtQuantity.getText(); // New Quantity

        // Generate new status based on quantity
        String newStatus = ItemVariables.determineStatus(newQuantity);

        // Get Supplier Name and ID from combo box (similar to how it was done in add method)
        String supplierInfo = jComboBox1.getSelectedItem().toString(); // Example: "John (S002)"
        String supplierId = supplierInfo.substring(supplierInfo.indexOf("(") + 1, supplierInfo.indexOf(")")); // Extract Supplier ID
        String supplierName = supplierInfo.substring(0, supplierInfo.indexOf(" (")); // Extract Supplier Name

        // Retrieve other data (new item details)
        String itemId = (String) jTable1.getValueAt(selectedRow, 0); // Get the Item ID from the selected row
        ItemVariables updatedItem = new ItemVariables(itemId, newItemName, supplierId, supplierName, newQuantity);

        // Get the updated details from the ItemVariables object
        ItemDetails itemDetails = updatedItem.getItemDetails();

        String itemIdFromDetails = itemDetails.getItemId();
        String itemNameFromDetails = itemDetails.getItemName();
        String SupplierIdFromDetails = itemDetails.getSupplierId();
        String SupplierNameFromDetails = itemDetails.getSupplierName();
        String QuantityFromDetails = itemDetails.getQuantity();

        // Update the table row with new details
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setValueAt(itemIdFromDetails, selectedRow, 0); // Update Item ID
        model.setValueAt(itemNameFromDetails, selectedRow, 1); // Update Item Name
        model.setValueAt(SupplierIdFromDetails, selectedRow, 2); // Update Supplier ID
        model.setValueAt(SupplierNameFromDetails, selectedRow, 3); // Update Supplier Name
        model.setValueAt(QuantityFromDetails, selectedRow, 4); // Update Quantity
        model.setValueAt(newStatus, selectedRow, 5); // Update Status
        saveTableToFile();

        // Show success message
        JOptionPane.showMessageDialog(this, "Item updated successfully!");
    }//GEN-LAST:event_btnupdateActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String searchQuery = txtsearch.getText().trim();  // Get the search query from the text field
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        boolean matchFound = false;

        // Loop through the rows of the table to search for the item
        for (int i = 0; i < model.getRowCount(); i++) {
            String itemId = model.getValueAt(i, 0).toString();  // Get the Item ID (assumed to be in the first column)

            // Check if the search query matches the Item ID
            if (itemId.equalsIgnoreCase(searchQuery)) {
                // Select the matching row
                jTable1.setRowSelectionInterval(i, i);

                // Scroll the table to make the selected row visible
                jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));

                // Set matchFound to true and break the loop once a match is found
                matchFound = true;
                break;
            }
        }

        // If no match is found, display a message
        if (!matchFound) {
            JOptionPane.showMessageDialog(this, "Item not found.");
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsearchActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        ItemManagement itemmanage = new ItemManagement();
        itemmanage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        SupplierManagement viewsupplierpage = new SupplierManagement();
        viewsupplierpage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        ViewListofApprovedIM approvelist = new ViewListofApprovedIM();
        approvelist.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton7ActionPerformed
    
    
    
    
    private void loadSuppliers() {
    String supplierFilePath = AppPaths.dataFile("supplier.txt");
        jComboBox1.removeAllItems(); // Clear existing items

        try (BufferedReader br = new BufferedReader(new FileReader(supplierFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] supplierData = line.split(",", -1); // Split line into columns
                if (supplierData.length >= 2) { // Check for valid data (Supplier ID, Name)
                    jComboBox1.addItem(supplierData[1] + " (" + supplierData[0] + ")");
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading supplier data: " + e.getMessage());
        }
    }
    
    private void loadTableFromFile() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Clear any existing rows in the table

    String filePath = AppPaths.dataFile("item.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",", -1); // Split by commas
                if (rowData.length == 6) { // Ensure correct number of columns
                    model.addRow(rowData); // Add row to table

                    // Extract the numeric part of the Item ID and update lastItemId
                    String itemId = rowData[0]; // First column is Item ID
                    int numericId = Integer.parseInt(itemId.substring(1)); // Remove "I" prefix and parse as integer
                    if (numericId > lastItemId) {
                        lastItemId = numericId; // Keep track of the highest ID
                    }
                } else {
                    System.out.println("Invalid line format: " + line);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading data from file: " + e.getMessage());
        }
    }
    private void saveTableToFile() {
    String filePath = AppPaths.dataFile("item.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

            for (int i = 0; i < model.getRowCount(); i++) {
                String row = model.getValueAt(i, 0) + "," + 
                             model.getValueAt(i, 1) + "," + 
                             model.getValueAt(i, 2) + "," + 
                             model.getValueAt(i, 3) + "," + 
                             model.getValueAt(i, 4) + "," +
                             model.getValueAt(i, 5);
                bw.write(row);
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
        }
    }
    

    
   
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ItemManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Sidepane;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnupdate;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtItemName;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables
}
