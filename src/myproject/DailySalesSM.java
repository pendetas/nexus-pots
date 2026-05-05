
package myproject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;









public class DailySalesSM extends javax.swing.JFrame {

    private final DefaultTableModel tableModel;
    private final DefaultTableModel tableModel2;
    private int lastItemId = 0;
    public DailySalesSM() {
        initComponents();
        tableModel = new DefaultTableModel(new Object[]{"Item ID", "Item Name", "Supplier ID", "Supplier Name", "Quantity", "Status"}, 0);  
        tableModel2 = new DefaultTableModel(new Object[]{"Item ID", "Quantity Added", "Date"}, 0);
        SalesTable.setModel (tableModel2);
        jTable1.setModel (tableModel);
        loadItemTableFromFile();
        loadDailySalesTableFromFile();
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        SalesTable = new javax.swing.JTable();
        AddSalesBtn = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txtnewitem1 = new javax.swing.JTextField();
        txtdate = new com.toedter.calendar.JDateChooser();
        txtquantity = new javax.swing.JSpinner();
        Sidepane1 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SalesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Quantity", "Date"
            }
        ));
        SalesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SalesTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(SalesTable);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 410, 330, 150));

        AddSalesBtn.setBackground(new java.awt.Color(255, 204, 51));
        AddSalesBtn.setText("Enter");
        AddSalesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddSalesBtnActionPerformed(evt);
            }
        });
        jPanel2.add(AddSalesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 520, 200, -1));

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
        jScrollPane4.setViewportView(jTable1);

        jPanel2.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 160, 810, 210));
        jPanel2.add(txtnewitem1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 440, 200, -1));
        jPanel2.add(txtdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 440, 200, -1));
        jPanel2.add(txtquantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 520, 200, -1));

        Sidepane1.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton11.setBackground(new java.awt.Color(255, 204, 0));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setText("Create PR");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane1.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 280, 350, -1));

        jButton12.setBackground(new java.awt.Color(255, 0, 0));
        jButton12.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("Log Out/Switch User");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        Sidepane1.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 310, 350, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("View List Of Items");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 220, 350, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("SALES MANAGER");
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, -1, 30));

        Sidepane1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jButton6.setBackground(new java.awt.Color(255, 204, 0));
        jButton6.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton6.setText("Daily Sales Entry");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        Sidepane1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 250, 350, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 390, 400, 280));

        jPanel2.add(Sidepane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Date:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 410, -1, -1));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Daily Sales Item");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 380, -1, -1));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Item ID:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 410, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Quantity Sold:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 490, -1, -1));

        jPanel1.setBackground(new java.awt.Color(255, 204, 51));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel8.setText("Daily Sales Entry");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(358, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(314, 314, 314))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(44, 44, 44))
        );

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("List of Item");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 130, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SalesTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SalesTableMouseClicked
      
    }//GEN-LAST:event_SalesTableMouseClicked

    private void AddSalesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddSalesBtnActionPerformed
        // Get the quantity from the JSpinner
   int quantity = (Integer) txtquantity.getValue();
    
  

    // Get the item ID and date from their respective fields
    String newitem = txtnewitem1.getText();
    if (newitem.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Item ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
        return; // Exit if no item ID is entered
    }

    if (txtdate.getDate() == null) {
        JOptionPane.showMessageDialog(this, "Please select a valid date.", "Error", JOptionPane.ERROR_MESSAGE);
        return; // Exit if date is invalid
    }

    SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
    String date = dateformat.format(txtdate.getDate());
     String updatedStatus = (quantity > 100) ? "In Stock" : "Low";

    // Add a new row to the table with the collected data (item ID, quantity, and date)
    Object[] newRow = { newitem, quantity, date };
    tableModel2.addRow(newRow);

    // Write data to the file
    writeDataToSalesFile(newitem, quantity, date);

    updateItemTableQuantity(newitem, quantity);
    }//GEN-LAST:event_AddSalesBtnActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int selectedRow = jTable1.getSelectedRow(); // Get the selected row index
        if (selectedRow != -1) { // Ensure a row is selected
       //     // Populate fields from the table row
            txtnewitem1.setText(jTable1.getValueAt(selectedRow, 0).toString());
            
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        listofitemsSM listitem = new listofitemsSM ();
        listitem.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        listofitemsSM listitem = new listofitemsSM ();
        listitem.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        DailySalesSM dailysales = new DailySalesSM ();
        dailysales.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed
    
    private void loadItemTableFromFile() {
        
        
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        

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
    
    private void loadDailySalesTableFromFile() {
        
        
    DefaultTableModel model = (DefaultTableModel) SalesTable.getModel();
        

    String filePath = AppPaths.dataFile("dailysales.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",", -1); // Split by commas
                if (rowData.length == 3) { // Ensure correct number of columns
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
    
    private void writeDataToSalesFile(String itemId, int quantity, String date) {
    String filePath = AppPaths.dataFile("dailysales.txt");

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
        writer.write(itemId + "," + quantity + "," + date); // Write the data in CSV format
        writer.newLine(); // Add a new line after each entry
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error writing to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }


    }
    
    
    
  private void updateItemTableQuantity(String itemID, int quantityAdded) {
    DefaultTableModel itemTableModel = (DefaultTableModel) jTable1.getModel();
    boolean found = false;

    // Iterate through the Item table to find the corresponding item
    for (int row = 0; row < itemTableModel.getRowCount(); row++) {
        String currentItemID = itemTableModel.getValueAt(row, 0).toString(); // Item ID is in column 0
        if (currentItemID.equals(itemID)) {
            // Assuming Quantity is in column 4, get the current quantity from the Item table
            String currentQuantityStr = itemTableModel.getValueAt(row, 4).toString(); // Current quantity in the item table
            try {
                // Convert the current quantity to an integer
                int currentQuantity = Integer.parseInt(currentQuantityStr);

                // Add the quantity from the JSpinner to the current quantity
                int updatedQuantity = currentQuantity  - quantityAdded; // Substract the quantities

                // Update the quantity in the item table with the summed value
                itemTableModel.setValueAt(updatedQuantity, row, 4);

                // Determine and update the status based on the updated quantity
                String updatedStatus = (updatedQuantity > 100) ? "In Stock" : "Low";
                itemTableModel.setValueAt(updatedStatus, row, 5); // Assuming Status is in column 5

                // Update the file for both quantity and status
                updateItemFile(itemID, updatedQuantity, updatedStatus);

                JOptionPane.showMessageDialog(this, "Quantity and status updated successfully.");
                found = true;
                break; // Exit the loop once the item is found and updated
            } catch (NumberFormatException e) {
                // Handle the case where the quantity is not a valid number
                JOptionPane.showMessageDialog(this, "Invalid quantity format: " + currentQuantityStr, "Error", JOptionPane.ERROR_MESSAGE);
                return; // Stop execution if there is an invalid format
            }
        }
    }
}
    
     private void updateItemFile(String itemID, int updatedQuantity, String updatedStatus) {
    String filePath = AppPaths.dataFile("item.txt");

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        ArrayList<String> lines = new ArrayList<>();
        String line;

        while ((line = reader.readLine()) != null) {
            // Modify the line with the corresponding Item ID
            if (line.startsWith(itemID + ",")) {
                String[] data = line.split(",");
                data[4] = String.valueOf(updatedQuantity); // Assuming quantity is in column 4
                data[5] = updatedStatus; // Assuming status is in column 5
                line = String.join(",", data);
            }
            lines.add(line);
        }

        // Write back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String updatedLine : lines) {
                writer.write(updatedLine);
                writer.newLine();
            }
        }

        JOptionPane.showMessageDialog(this, "Item file updated successfully.");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error updating item file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
            java.util.logging.Logger.getLogger(DailySalesSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DailySalesSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DailySalesSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DailySalesSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DailySalesSM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddSalesBtn;
    private javax.swing.JTable SalesTable;
    private javax.swing.JPanel Sidepane1;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private com.toedter.calendar.JDateChooser txtdate;
    private javax.swing.JTextField txtnewitem1;
    private javax.swing.JSpinner txtquantity;
    // End of variables declaration//GEN-END:variables

  
}
