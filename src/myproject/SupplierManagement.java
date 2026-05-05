
package myproject;

import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class SupplierManagement extends javax.swing.JFrame {

    private final DefaultTableModel tableModel;
       int supplierCounter = 0;
    
    
    
    public SupplierManagement() {
        initComponents();
        tableModel = new DefaultTableModel(new Object[]{"Supplier ID", "Supplier Name", "Address", "Phone Number"}, 0);       
        SupplierTable.setModel (tableModel);
        loadTableFromFile();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        SupplierTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtexistedid = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnadd = new javax.swing.JButton();
        btnupdate = new javax.swing.JButton();
        txtSupplierName = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        txtPhoneNumber1 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SupplierTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Supplier ID", "Supplier Name", "Address", "Phone Number"
            }
        ));
        SupplierTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SupplierTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(SupplierTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 160, 520, 370));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Search Existed Supplier ID:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 170, -1, -1));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Phone Number:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 320, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Name:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 240, -1, -1));

        txtexistedid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtexistedidActionPerformed(evt);
            }
        });
        jPanel1.add(txtexistedid, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 200, 210, 30));

        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        jPanel1.add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 490, 80, 30));

        btnadd.setText("Add");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });
        jPanel1.add(btnadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 490, 80, 30));

        btnupdate.setText("Update");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });
        jPanel1.add(btnupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 490, 80, 30));

        txtSupplierName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSupplierNameActionPerformed(evt);
            }
        });
        jPanel1.add(txtSupplierName, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 270, 300, 30));

        txtAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAddressActionPerformed(evt);
            }
        });
        jPanel1.add(txtAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 440, 300, 30));

        SearchBtn.setText("Search");
        SearchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBtnActionPerformed(evt);
            }
        });
        jPanel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 200, 80, 30));

        txtPhoneNumber1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPhoneNumber1ActionPerformed(evt);
            }
        });
        jPanel1.add(txtPhoneNumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 360, 300, 30));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Sitka Text", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Address:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 410, -1, -1));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBackground(new java.awt.Color(255, 204, 0));
        jButton10.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton10.setText("Item Entry");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 250, 360, -1));

        jButton11.setBackground(new java.awt.Color(255, 0, 0));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Log Out/Switch User");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 310, 360, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("Supplier Entry");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 220, 360, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("INVENTORY");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, -1, -1));

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("MANAGER");
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, -1, -1));

        Sidepane.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jButton7.setBackground(new java.awt.Color(255, 204, 0));
        jButton7.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton7.setText("Update Item Stock");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 280, 360, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 390, 400, 280));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        jPanel2.setBackground(new java.awt.Color(255, 204, 51));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel6.setText("Supplier Entry");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(382, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(322, 322, 322))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel6)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed

        int selectedRow = SupplierTable.getSelectedRow();

        if (selectedRow != -1) { // Check if a row is selected
            String updatedName = txtSupplierName.getText().trim();
            String updatedAddress = txtAddress.getText().trim();
            String updatedPhone = txtPhoneNumber1.getText().trim();

            if (updatedName.isEmpty() || updatedAddress.isEmpty() || updatedPhone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            if (!updatedPhone.matches("\\d{10}")) { // Validate phone number
                JOptionPane.showMessageDialog(this, "Invalid phone number. Please enter 10 digits.");
                return;
            }

            // Update the table
            SupplierTable.setValueAt(updatedName, selectedRow, 1);
            SupplierTable.setValueAt(updatedAddress, selectedRow, 2);
            SupplierTable.setValueAt(updatedPhone, selectedRow, 3);

            saveTableToFile(); // Save updates to file

            // Clear the input fields
            txtSupplierName.setText("");
            txtAddress.setText("");
            txtPhoneNumber1.setText("");

            JOptionPane.showMessageDialog(this, "Supplier updated successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to update.");
        }
    }//GEN-LAST:event_btnupdateActionPerformed

    private void txtAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAddressActionPerformed

    private void txtSupplierNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSupplierNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSupplierNameActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        DefaultTableModel tblModel = (DefaultTableModel) SupplierTable.getModel();

        // Generate the Supplier ID based on existing records

        // Specify the full file path for supplier.txt
        String filePath = AppPaths.dataFile("supplier.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                supplierCounter++;  // Count the existing rows
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading supplier.txt: " + e.getMessage());
        }

        // Generate the next supplier ID
        String supplierID = String.format("S%03d", supplierCounter + 1);

        // Get input field values
        String supplierName = txtSupplierName.getText().trim();
        String address = txtAddress.getText().trim();
        String phoneNumber = txtPhoneNumber1.getText().trim();

        // Validate inputs
        if (supplierName.isEmpty() || address.isEmpty() || phoneNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        // Validate phone number (example: must be 10 digits)
        if (!phoneNumber.matches("\\d{10}")) {  // Example: Must be 10 digits
            JOptionPane.showMessageDialog(this, "Invalid phone number. Please enter 10 digits.");
            return;
        }

        // Add a new row to the table
        String[] newRow = {supplierID, supplierName, address, phoneNumber};
        tblModel.addRow(newRow);

        // Write the new supplier data to the file using the full file path
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(supplierID + "," + supplierName + "," + address + "," + phoneNumber);
            bw.newLine();  // Move to the next line in the file
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + e.getMessage());
            return;
        }

        // Clear input fields
        txtSupplierName.setText("");
        txtAddress.setText("");
        txtPhoneNumber1.setText("");

        JOptionPane.showMessageDialog(this, "Supplier added successfully with ID: " + supplierID);
    }//GEN-LAST:event_btnaddActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed

        DefaultTableModel tblModel = (DefaultTableModel) SupplierTable.getModel();
        int selectedRow = SupplierTable.getSelectedRow();

        if (selectedRow != -1) { // Check if a row is selected
            tblModel.removeRow(selectedRow); // Remove the row
            saveTableToFile(); // Save changes to the file
            JOptionPane.showMessageDialog(this, "Row deleted successfully.");
        } else {
            if (SupplierTable.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty.");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a single row to delete.");
            }
        }
    }//GEN-LAST:event_btndeleteActionPerformed

    private void txtexistedidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtexistedidActionPerformed

    }//GEN-LAST:event_txtexistedidActionPerformed

    private void SupplierTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SupplierTableMouseClicked
        int selectedRow = SupplierTable.getSelectedRow();
         txtexistedid.setText(SupplierTable.getValueAt(selectedRow, 0).toString());

        txtSupplierName.setText(SupplierTable.getValueAt(selectedRow, 1).toString());  // Supplier Name
        txtAddress.setText(SupplierTable.getValueAt(selectedRow, 2).toString()); // Address
        txtPhoneNumber1.setText(SupplierTable.getValueAt(selectedRow, 3).toString());
    }//GEN-LAST:event_SupplierTableMouseClicked

    private void txtPhoneNumber1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPhoneNumber1ActionPerformed
       
    }//GEN-LAST:event_txtPhoneNumber1ActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        String searchQuery = txtexistedid.getText().trim();  // Get the search query from the text field
        DefaultTableModel model = (DefaultTableModel) SupplierTable.getModel();
        boolean matchFound = false;

        // Loop through the rows of the table to search for the item
        for (int i = 0; i < model.getRowCount(); i++) {
            String supplierId = model.getValueAt(i, 0).toString();  // Get the Item ID (assumed to be in the first column)

            // Check if the search query matches the Item ID
            if (supplierId.equalsIgnoreCase(searchQuery)) {
                // Select the matching row
                SupplierTable.setRowSelectionInterval(i, i);

                // Scroll the table to make the selected row visible
                SupplierTable.scrollRectToVisible(SupplierTable.getCellRect(i, 0, true));

                // Set matchFound to true and break the loop once a match is found
                matchFound = true;
                break;
            }
        }

        // If no match is found, display a message
        if (!matchFound) {
            JOptionPane.showMessageDialog(this, "Item not found.");
        }
        
    }//GEN-LAST:event_SearchBtnActionPerformed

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
    private void saveTableToFile() {
        try {
            // Use the absolute path
            FileWriter writer = new FileWriter(AppPaths.dataFile("supplier.txt"));
            BufferedWriter bw = new BufferedWriter(writer);

            // Iterate through each row in the table and write to the file
            DefaultTableModel model = (DefaultTableModel) SupplierTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                String supplierID = model.getValueAt(i, 0).toString();
                String supplierName = model.getValueAt(i, 1).toString();
                String address = model.getValueAt(i, 2).toString();
                String phoneNumber = model.getValueAt(i, 3).toString();

                // Write data to file, each value separated by a comma
                bw.write(supplierID + "," + supplierName + "," + address + "," + phoneNumber);
                bw.newLine(); // Move to the next line in the file
            }

            bw.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving data to file: " + e.getMessage());
        }
    }
    
    private void loadTableFromFile() {
        
        
        DefaultTableModel model = (DefaultTableModel) SupplierTable.getModel();
        String filePath = AppPaths.dataFile("supplier.txt");
         

        

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",", -1); // Split by commas
                if (rowData.length == 4) { // Ensure correct number of columns
                    model.addRow(rowData); // Add row to table
                } else {
                    System.out.println("Invalid line format: " + line);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading data from file: " + e.getMessage());
            e.printStackTrace();
        }
      
    }

    
    
    
    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SupplierManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SupplierManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SupplierManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SupplierManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SupplierManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton SearchBtn;
    private javax.swing.JPanel Sidepane;
    private javax.swing.JTable SupplierTable;
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnupdate;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtPhoneNumber1;
    private javax.swing.JTextField txtSupplierName;
    private javax.swing.JTextField txtexistedid;
    // End of variables declaration//GEN-END:variables
}
