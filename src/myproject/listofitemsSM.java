/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

/**
 *
 * @author Project Contributor
 */
public class listofitemsSM extends javax.swing.JFrame {

    
    private final DefaultTableModel tableModel;
    private int lastItemId = 0;
    public listofitemsSM() {
        initComponents();
        
        tableModel = new DefaultTableModel(new Object[]{"Item ID", "Item Name", "Supplier ID", "Supplier Name", "Quantity", "Status"}, 0);       
        jTable1.setModel (tableModel);
        loadTableFromFile();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtclickeditem = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        CreatePRAction = new javax.swing.JButton();
        btnFilterLow = new javax.swing.JButton();
        Sidepane1 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 620));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 0));

        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel2.setText("View List of Items");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(346, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(310, 310, 310))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(49, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(41, 41, 41))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        txtclickeditem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclickeditemActionPerformed(evt);
            }
        });
        jPanel1.add(txtclickeditem, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 510, 220, 30));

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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 150, 830, 310));

        CreatePRAction.setBackground(new java.awt.Color(255, 204, 51));
        CreatePRAction.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        CreatePRAction.setText("Create PR ");
        CreatePRAction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CreatePRActionActionPerformed(evt);
            }
        });
        jPanel1.add(CreatePRAction, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 510, 130, 30));

        btnFilterLow.setBackground(new java.awt.Color(255, 204, 51));
        btnFilterLow.setText("Filter Low Items");
        btnFilterLow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterLowActionPerformed(evt);
            }
        });
        jPanel1.add(btnFilterLow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 510, 130, 30));

        Sidepane1.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane1.setPreferredSize(new java.awt.Dimension(340, 333));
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

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("SALES MANAGER");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, -1, 30));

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

        jPanel1.add(Sidepane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        jLabel3.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Item ID:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 480, -1, -1));

        jButton1.setBackground(new java.awt.Color(255, 204, 51));
        jButton1.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton1.setText("Search Item ID");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 510, 140, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 572, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
          int selectedRow = jTable1.getSelectedRow(); // Get the selected row index
        if (selectedRow != -1) { // Ensure a row is selected
            // Populate fields from the table row
            txtclickeditem.setText(jTable1.getValueAt(selectedRow, 0).toString()); // Item Name
            
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void txtclickeditemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclickeditemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclickeditemActionPerformed

    private void CreatePRActionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CreatePRActionActionPerformed
          if (txtclickeditem.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please search and select an item first.");
        return;
    }

    // Open the PurchaseRequisitionFeature GUI and pass the selected ITEMID
    PurchaseRequisitionSM prFeature = new PurchaseRequisitionSM(txtclickeditem);
    prFeature.setVisible(true);  
    this.dispose();

    }//GEN-LAST:event_CreatePRActionActionPerformed

    private void btnFilterLowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterLowActionPerformed
        DefaultTableModel model = (DefaultTableModel)jTable1.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        jTable1.setRowSorter(sorter);
        sorter.setRowFilter(RowFilter.regexFilter("(?i)Low", 5));
        
    }//GEN-LAST:event_btnFilterLowActionPerformed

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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String searchQuery = txtclickeditem.getText().trim();  // Get the search query from the text field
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
    }//GEN-LAST:event_jButton1ActionPerformed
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
            java.util.logging.Logger.getLogger(listofitemsSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(listofitemsSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(listofitemsSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(listofitemsSM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new listofitemsSM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CreatePRAction;
    private javax.swing.JPanel Sidepane1;
    private javax.swing.JButton btnFilterLow;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtclickeditem;
    // End of variables declaration//GEN-END:variables

    private void clearFields() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
