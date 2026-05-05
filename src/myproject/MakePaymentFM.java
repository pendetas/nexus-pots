/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Project Contributor
 */
public class MakePaymentFM extends javax.swing.JFrame {

    /**
     * Creates new form MakePaymentFM
     */
    private final DefaultTableModel tableModel;
    public MakePaymentFM() {
        initComponents();
        tableModel = new DefaultTableModel(new Object[]{"PO ID", "Item ID", "Item Name", "Quantity", "Total", "Payment Status"}, 0);
        ApprovePOTable.setModel (tableModel);
        loadApprovePOTableFromFile();
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ApprovePOTable = new javax.swing.JTable();
        PaymentBtn = new javax.swing.JButton();
        txtnewitem = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ApprovePOTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PO ID", "Item ID", "Item Name", "Quantity", "Total", "Payment Status"
            }
        ));
        ApprovePOTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApprovePOTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(ApprovePOTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 150, 850, 290));

        PaymentBtn.setText("Make Payment");
        PaymentBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PaymentBtnActionPerformed(evt);
            }
        });
        jPanel1.add(PaymentBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 470, 160, 30));
        jPanel1.add(txtnewitem, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 470, 260, 30));

        SearchBtn.setText("Search");
        SearchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBtnActionPerformed(evt);
            }
        });
        jPanel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 470, 160, 30));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBackground(new java.awt.Color(255, 204, 0));
        jButton10.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton10.setText("Payment to Supplier");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 340, -1));

        jButton11.setBackground(new java.awt.Color(255, 51, 0));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Log Out/Switch User");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 340, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("Purchase Order Approval");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 340, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FINANCE MANAGER");
        jPanel5.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        Sidepane.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 440, 370, 180));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        jPanel2.setBackground(new java.awt.Color(255, 204, 51));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel5.setText("Payment to Supplier");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(327, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(303, 303, 303))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel5)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ApprovePOTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApprovePOTableMouseClicked
        int selectedRow = ApprovePOTable.getSelectedRow(); // Get the selected row index
        if (selectedRow != -1) { // Ensure a row is selected
            //     // Populate fields from the table row
            txtnewitem.setText(ApprovePOTable.getValueAt(selectedRow, 0).toString()); // Item Name
        }

    }//GEN-LAST:event_ApprovePOTableMouseClicked

    private void PaymentBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PaymentBtnActionPerformed
        int selectedRow = ApprovePOTable.getSelectedRow(); // Get the selected row index

    if (selectedRow != -1) { // Ensure a row is selected
        DefaultTableModel tblmodel = (DefaultTableModel) ApprovePOTable.getModel();

        // Update the Payment Status column (last column) to "paid"
            tblmodel.setValueAt("paid", selectedRow, 5); 

            // File path for approvepurchaseorder.txt
            String approvedFilePath = AppPaths.dataFile("approvepurchaseorder.txt");

            try (BufferedReader reader = new BufferedReader(new FileReader(approvedFilePath))) {
                ArrayList<String> lines = new ArrayList<>();
                String line;

                // Read all lines from approvepurchaseorder.txt into ArrayList
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }

                // Update the corresponding line in approvepurchaseorder.txt
                String[] rowData = lines.get(selectedRow).split(","); // Split the line into columns
                rowData[11] = "paid"; // Update the Payment Status column (index 11)
                String updatedRow = String.join(",", rowData); // Join the updated columns back into a single line
                lines.set(selectedRow, updatedRow); // Replace the line in the ArrayList

                // Write the updated data back to approvepurchaseorder.txt
                try (FileWriter approvedWriter = new FileWriter(approvedFilePath)) {
                    for (String updatedLine : lines) {
                        approvedWriter.write(updatedLine + "\n"); // Write each line back to the file
                    }
                }

                JOptionPane.showMessageDialog(this, "Payment status updated to 'paid' for the selected row!");

            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error reading or writing to approvepurchaseorder.txt.");
            }
        } else {
            // Handle cases where no row is selected
            if (ApprovePOTable.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to update the payment status.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_PaymentBtnActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        
         String searchQuery = txtnewitem.getText().trim();  // Get the search query from the text field
        DefaultTableModel model = (DefaultTableModel) ApprovePOTable.getModel();
        boolean matchFound = false;

        // Loop through the rows of the table to search for the item
        for (int i = 0; i < model.getRowCount(); i++) {
            String itemId = model.getValueAt(i, 0).toString();  // Get the Item ID (assumed to be in the first column)

            // Check if the search query matches the Item ID
            if (itemId.equalsIgnoreCase(searchQuery)) {
                // Select the matching row
                ApprovePOTable.setRowSelectionInterval(i, i);

                // Scroll the table to make the selected row visible
                ApprovePOTable.scrollRectToVisible(ApprovePOTable.getCellRect(i, 0, true));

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
        MakePaymentFM payment = new MakePaymentFM();
        payment.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        POApprovalManagementFM approve = new POApprovalManagementFM();
        approve.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    private void loadApprovePOTableFromFile() {
        
        
         String filePath = AppPaths.dataFile("approvepurchaseorder.txt"); 

    DefaultTableModel tblmodel = (DefaultTableModel)ApprovePOTable.getModel();

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue; // Skip empty lines
            }

            String[] data = line.split(","); // Split the line into columns

            // Ensure there are enough columns in the data
            if (data.length == 12) {
                try {
                    // Convert data[7] (the quantity) to a double first, then cast it to an integer
                    double quantityAddedDouble = Double.parseDouble(data[7]);
                    int quantityAdded = (int) quantityAddedDouble; // Truncate the decimal part

                    // Extract only the required columns: 0, 2, 3, and 7 (quantity converted to integer)
                    String[] filteredData = { data[0], data[2], data[3], String.valueOf(quantityAdded), data[9], data[11] };

                    tblmodel.addRow(filteredData); // Add the filtered row to the table
                } catch (NumberFormatException e) {
                    // Handle the case where the quantity in data[7] is not a valid number
                    JOptionPane.showMessageDialog(this, "Invalid quantity format in the file: " + data[7], "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error reading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
            java.util.logging.Logger.getLogger(MakePaymentFM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MakePaymentFM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MakePaymentFM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MakePaymentFM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MakePaymentFM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable ApprovePOTable;
    private javax.swing.JButton PaymentBtn;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JPanel Sidepane;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtnewitem;
    // End of variables declaration//GEN-END:variables
}
