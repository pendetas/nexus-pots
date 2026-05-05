/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JTextField;
import java.text.ParseException;

public class PurchaseOrderManagement extends javax.swing.JFrame {
    private static int POCounter = 0;
    private  DefaultTableModel PMModel;
    
    
    public PurchaseOrderManagement(JTextField txtPRID) {
        initComponents();
        PMModel = new DefaultTableModel(new Object[]{"PO ID", "ITEM ID", "ITEM NAME", "SUPPLIERID", "SUPPLIERNAME","DATE","QUANTITY", "PRICE","TOTAL","STATUS"}, 0);       
        POtable.setModel (PMModel);
        
        loadPOdata();
        LoadItemToTextField(txtPRID);
        AddPO();
        
    }
    
    

    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        backtoPRbtn = new javax.swing.JButton();
        Deletebtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        POtable = new javax.swing.JTable();
        txtdate = new com.toedter.calendar.JDateChooser();
        Updatebtn = new javax.swing.JButton();
        txtfounditem = new javax.swing.JTextField();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setPreferredSize(new java.awt.Dimension(1100, 550));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 0));

        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel2.setText("Create Purchase Order");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(316, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(198, 198, 198))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(44, 44, 44))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Date:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 410, 70, 20));

        backtoPRbtn.setBackground(new java.awt.Color(255, 204, 0));
        backtoPRbtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        backtoPRbtn.setText("Back to PR");
        backtoPRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backtoPRbtnActionPerformed(evt);
            }
        });
        jPanel1.add(backtoPRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 500, 140, 30));

        Deletebtn.setBackground(new java.awt.Color(255, 51, 0));
        Deletebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        Deletebtn.setText("Delete Row");
        Deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Deletebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 500, 140, 30));

        POtable.setBackground(new java.awt.Color(204, 204, 204));
        POtable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        POtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PO ID", "Item ID", "Item Name", "Supplier ID", "Supplier Name", "Date", "Quantity", "Price", "Total", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, true, false, true, true, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        POtable.getTableHeader().setReorderingAllowed(false);
        POtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                POtableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(POtable);
        if (POtable.getColumnModel().getColumnCount() > 0) {
            POtable.getColumnModel().getColumn(4).setResizable(false);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, 850, 250));
        jPanel1.add(txtdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 440, 140, 30));

        Updatebtn.setBackground(new java.awt.Color(255, 204, 0));
        Updatebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Updatebtn.setText("Update Row");
        Updatebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Updatebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 500, 140, 30));

        txtfounditem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtfounditemActionPerformed(evt);
            }
        });
        jPanel1.add(txtfounditem, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, 140, 30));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane.setPreferredSize(new java.awt.Dimension(340, 333));
        Sidepane.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBackground(new java.awt.Color(255, 204, 0));
        jButton10.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton10.setText("Create Purchase Requisition");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 340, -1));

        jButton11.setBackground(new java.awt.Color(255, 0, 0));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Log Out/Switch User");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 330, 350, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("Create Purchase Order");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 340, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("PURCHASE MANAGER");
        jPanel5.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        Sidepane.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jButton7.setBackground(new java.awt.Color(255, 204, 0));
        jButton7.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton7.setText("View List of Item");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 340, -1));

        jButton8.setBackground(new java.awt.Color(255, 204, 0));
        jButton8.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton8.setText("View List of Supplier");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 340, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 460, 380, 140));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        jLabel7.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("PO ID:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 410, 70, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jPanel1.getAccessibleContext().setAccessibleName("");

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void LoadItemToTextField(JTextField txtPRID) {
        // Assuming jComboBox1 is the combo box in PurchaseRequisitionFeature
        txtfounditem.setText(txtPRID.getText());
    }
    private void backtoPRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backtoPRbtnActionPerformed
        ListofPRPM openPRPM = new ListofPRPM();
        openPRPM.setVisible(true);
        this.dispose();
       
    }//GEN-LAST:event_backtoPRbtnActionPerformed

    private void DeletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeletebtnActionPerformed

        DefaultTableModel tablemodel = (DefaultTableModel) POtable.getModel();
        int selectedRow = POtable.getSelectedRow();

        if (POtable.getSelectedRowCount() == 1) {
            // If a single row is selected then delete
            // Get the file path
            String filePath = AppPaths.dataFile("purchaseorder.txt");

            // Read the existing lines from the file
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
                tablemodel.removeRow(selectedRow); // This updates the JTable

                JOptionPane.showMessageDialog(this, "Row deleted successfully!");

            } catch (IOException e) {
                e.printStackTrace();
                // Handle the exception, e.g., display an error message to the user
                JOptionPane.showMessageDialog(this, "Error reading or writing to file.");
            }
        } else {
            if (POtable.getRowCount() == 0) {
                // If table is empty then display a message
                JOptionPane.showMessageDialog(this, "Table is empty.");
            } else {
                // If multiple rows are selected or none
                JOptionPane.showMessageDialog(this, "Please select a single row to be deleted.");
            }
        }
    }//GEN-LAST:event_DeletebtnActionPerformed

    private void POtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_POtableMouseClicked
        int selectedRow = POtable.getSelectedRow();
        PMModel = new DefaultTableModel(new Object[]{"PO ID", "ITEM ID", "ITEM NAME", "SUPPLIERID", "SUPPLIERNAME","DATE","QUANTITY", "PRICE","TOTAL","STATUS"}, 0);       
        DefaultTableModel tblmodel = (DefaultTableModel) POtable.getModel(); 
       
        String tbldate = tblmodel.getValueAt(selectedRow, 5).toString();
        String tblpo = tblmodel.getValueAt(selectedRow, 0).toString();// DATE

        // Populate the input fields
 
        // Parse and set the date in JDateChooser
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = dateFormat.parse(tbldate); // Parse the string to a Date object
            txtdate.setDate(date); // Set the date in JDateChooser
        } catch (ParseException e) {
            e.printStackTrace(); // Handle the exception if parsing fails
        }
        
        
        txtfounditem.setText(tblpo);
    }//GEN-LAST:event_POtableMouseClicked

    private void UpdatebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdatebtnActionPerformed
        DefaultTableModel tblmodel = (DefaultTableModel) POtable.getModel(); 
        int selectedRow = POtable.getSelectedRow(); // Store the selected row index

        if (POtable.getSelectedRowCount() == 1) { // If a single row is selected, then update
        // Retrieve data from the UI components
         // ITEM ID
        
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateformat.format(txtdate.getDate()); // DATE

        // Update the JTable model
        // ITEM ID
        // PRICE
        tblmodel.setValueAt(date, selectedRow, 5); // DATE

        JOptionPane.showMessageDialog(this, "Update Successfully!");

        //----------MODIFY DATA WITHIN THE TEXT FILE FUNCTION--------------//
        String filePath = AppPaths.dataFile("purchaseorder.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            ArrayList<String> lines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line); // Store all file lines into the ArrayList
            }

            // Update the corresponding line in the ArrayList
            String[] objects = lines.get(selectedRow).split(","); // Split the line into columns
             // Update ITEM ID
            objects[6] = date; // Update DATE
            lines.set(selectedRow, String.join(",", objects)); // Join the updated columns back into a single line

            // Write the updated data back to the text file
            try (FileWriter writer = new FileWriter(filePath)) {
                for (String updatedLine : lines) {
                    writer.write(updatedLine + "\n"); // Write each line back to the file
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error reading or writing to file.");
        }

    } else {
        if (POtable.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Table is empty");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a single row for update");
        }
    }
    }//GEN-LAST:event_UpdatebtnActionPerformed

    private void txtfounditemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtfounditemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtfounditemActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        ListofItemsPM items = new ListofItemsPM();
        items.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        ListofPRPM PR = new ListofPRPM();
        PR.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        ListofItemsPM items = new ListofItemsPM();
        items.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        ListofSupplierPM supplier = new ListofSupplierPM();
        supplier.setVisible(true);
        this.dispose();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

   private void loadPOdata() {
    String filePath = AppPaths.dataFile("purchaseorder.txt"); 

    DefaultTableModel tblmodel = (DefaultTableModel) POtable.getModel();

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue; 
            }
            String[] data = line.split(","); 

            if (data.length == 11) { 
                // Add row excluding the PR ID (data[1])
                tblmodel.addRow(new Object[]{data[0], data[2], data[3], data[4], data[5], data[6], data[7], data[8], data[9], data[10]});
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

   
   
   private  String generatePOID(){
    readLastPOID();
    POCounter++;
    return String.format("PO%03d", POCounter);
    }
    
    private void readLastPOID() {
        String filePath = AppPaths.dataFile("purchaseorder.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String poId = line.split(",")[0]; // Assume PR ID is the first entry
                if (poId.startsWith("PO")) {
                    int currentId = Integer.parseInt(poId.replace("PO", "")); 
                    POCounter = Math.max(POCounter, currentId); 
                }
            }
        } catch (IOException | NumberFormatException e) {
            // For missing file or formatting issues, just start from 0
            POCounter = 0; // Initialize the counter
        }
    }
    
  private void AddPO() {
    String selectedPRId = txtfounditem.getText();  // Get selected PR ID
    String itemID = "";
    String itemName = "";
    String supplierId = "";
    String supplierName = "";
    String date = "";
    String quantityStr = "";
    String priceStr = "";
    int quantity = 0;  // Initialize as double
    double price = 0.0;     // Initialize as double
    double total = 0.0;
    String status = "Pending";

    // Read item details from purchaserequisition.txt based on the selected PR ID
    try (BufferedReader reader = new BufferedReader(new FileReader(AppPaths.dataFile("purchaserequisition.txt")))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] itemData = line.split(",");
            if (itemData[0].equals(selectedPRId)) {
                itemID = itemData[1];
                itemName = itemData[2];
                supplierId = itemData[3];
                supplierName = itemData[4];
                date = itemData[8];
                quantityStr = itemData[5].trim(); // Keep as string
                priceStr = itemData[6].trim();    // Keep as string
                
                // Convert for calculations (parse as doubles)
                try {
                    quantity = Integer.parseInt(quantityStr);  // Parse as double
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity format: " + quantityStr);
                    return;
                }

                try {
                    price = Double.parseDouble(priceStr);  // Parse as double
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid price format: " + priceStr);
                    return;
                }

                total = quantity * price;  // Calculate total

                break;  // Exit loop once the matching PR ID is found
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading purchase requisition file: " + e.getMessage());
        return;
    }

    // Generate a new PO ID
    String poId = generatePOID();

    // Add a new row to the table
    Object[] newRow = {
        poId, itemID, itemName, supplierId, supplierName, date, quantity, price, total, status
    };
    PMModel.addRow(newRow);

    // Write the new PO data to a file
    writeDataToFile(poId, selectedPRId, itemID, itemName, supplierId, supplierName, date, quantity, price, total, status);

    JOptionPane.showMessageDialog(this, "Purchase Order successfully added!");
}

private void writeDataToFile(String poId, String selectedPRId, String itemID, String itemName, 
                             String supplierId, String supplierName, String date, 
                             double quantity, double price, double total, String status) {
    File file = new File(AppPaths.dataFile("purchaseorder.txt"));

    try (PrintWriter output = new PrintWriter(new FileWriter(file, true))) {
        // Write data to the file
        output.println(poId + "," + selectedPRId + "," + itemID + "," + itemName + "," + supplierId + "," 
                       + supplierName + "," + date + "," + quantity + "," + price + "," + total + "," + status);
        output.flush();
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error writing to purchase order file: " + e.getMessage());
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
            java.util.logging.Logger.getLogger(PurchaseOrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PurchaseOrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PurchaseOrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PurchaseOrderManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Deletebtn;
    private javax.swing.JTable POtable;
    private javax.swing.JPanel Sidepane;
    private javax.swing.JButton Updatebtn;
    private javax.swing.JButton backtoPRbtn;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser txtdate;
    private javax.swing.JTextField txtfounditem;
    // End of variables declaration//GEN-END:variables
}
