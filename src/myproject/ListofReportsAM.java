
package myproject;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;



public class ListofReportsAM extends javax.swing.JFrame {

    private DefaultTableModel tablemodelPO;
    private DefaultTableModel tablemodelsales;
    private int lastItemId = 0;
    public ListofReportsAM() {
        initComponents();
        tablemodelPO = new DefaultTableModel(new Object[]{"PO ID", "Item ID", "Item Name", "Quantity", "Total", "Payment Status"}, 0);
        tablemodelsales = new DefaultTableModel(new Object[]{"Item ID", "Quantity Added", "Date"}, 0);
        
        ApprovePOTable.setModel (tablemodelPO);
        SalesTable1.setModel(tablemodelsales);
        jscrollpanepo.setVisible(false);
        jscrollpanesales.setVisible(false);
        
      
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        SalesTable = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        OpenSalesClosePO = new javax.swing.JButton();
        OpenPOCloseSales = new javax.swing.JButton();
        jscrollpanesales = new javax.swing.JScrollPane();
        SalesTable1 = new javax.swing.JTable();
        jscrollpanepo = new javax.swing.JScrollPane();
        ApprovePOTable = new javax.swing.JTable();
        txtsearch = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        FinancePage = new javax.swing.JButton();
        SalesHome = new javax.swing.JButton();
        PurchasePage = new javax.swing.JButton();
        InventoryPage = new javax.swing.JButton();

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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 0));

        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel2.setText("List of Reports ");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(382, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(306, 306, 306))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel2)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, -1));

        OpenSalesClosePO.setText("Sales");
        OpenSalesClosePO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OpenSalesClosePOActionPerformed(evt);
            }
        });
        jPanel1.add(OpenSalesClosePO, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 470, 140, 30));
        OpenSalesClosePO.getAccessibleContext().setAccessibleDescription("");

        OpenPOCloseSales.setText("Recent PO");
        OpenPOCloseSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OpenPOCloseSalesActionPerformed(evt);
            }
        });
        jPanel1.add(OpenPOCloseSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, 140, 30));

        SalesTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Quantity", "Date"
            }
        ));
        SalesTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SalesTable1MouseClicked(evt);
            }
        });
        jscrollpanesales.setViewportView(SalesTable1);

        jPanel1.add(jscrollpanesales, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 160, 840, 280));

        ApprovePOTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PO ID", "Item ID", "Item Name", "Quantity Added"
            }
        ));
        ApprovePOTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApprovePOTableMouseClicked(evt);
            }
        });
        jscrollpanepo.setViewportView(ApprovePOTable);

        jPanel1.add(jscrollpanepo, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 160, 840, 280));
        jPanel1.add(txtsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 470, 180, 30));

        SearchBtn.setText("Search");
        SearchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBtnActionPerformed(evt);
            }
        });
        jPanel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 470, 140, 30));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton10.setBackground(new java.awt.Color(255, 204, 0));
        jButton10.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton10.setText("View List of Reports");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 250, 340, -1));

        jButton11.setBackground(new java.awt.Color(255, 0, 0));
        jButton11.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("Log Out/Switch User");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 400, 340, -1));

        jButton5.setBackground(new java.awt.Color(255, 204, 0));
        jButton5.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton5.setText("User Management");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 220, 340, -1));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setForeground(new java.awt.Color(204, 0, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("ADMINISTRATION");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("MANAGER");
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, -1, -1));

        Sidepane.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 460, 390, 140));

        FinancePage.setBackground(new java.awt.Color(255, 204, 0));
        FinancePage.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        FinancePage.setText("FM Home Page");
        FinancePage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinancePageActionPerformed(evt);
            }
        });
        Sidepane.add(FinancePage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 320, -1));

        SalesHome.setBackground(new java.awt.Color(255, 204, 0));
        SalesHome.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        SalesHome.setText("SM Home Page");
        SalesHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalesHomeActionPerformed(evt);
            }
        });
        Sidepane.add(SalesHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 280, 320, -1));

        PurchasePage.setBackground(new java.awt.Color(255, 204, 0));
        PurchasePage.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        PurchasePage.setText("PM Home Page");
        PurchasePage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PurchasePageActionPerformed(evt);
            }
        });
        Sidepane.add(PurchasePage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 320, -1));

        InventoryPage.setBackground(new java.awt.Color(255, 204, 0));
        InventoryPage.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        InventoryPage.setText("IM Home Page");
        InventoryPage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InventoryPageActionPerformed(evt);
            }
        });
        Sidepane.add(InventoryPage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 320, -1));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1200, 572));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void OpenPOCloseSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OpenPOCloseSalesActionPerformed
       loadApprovePOTableFromFile();
        jscrollpanepo.setVisible(true);
       jscrollpanesales.setVisible(false);
    }//GEN-LAST:event_OpenPOCloseSalesActionPerformed

    private void SalesTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SalesTableMouseClicked
        
    }//GEN-LAST:event_SalesTableMouseClicked

    private void SalesTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SalesTable1MouseClicked

    }//GEN-LAST:event_SalesTable1MouseClicked

    private void ApprovePOTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApprovePOTableMouseClicked
        

    }//GEN-LAST:event_ApprovePOTableMouseClicked

    private void OpenSalesClosePOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OpenSalesClosePOActionPerformed
        loadDailySalesTableFromFile() ;
        jscrollpanesales.setVisible(true);
        jscrollpanepo.setVisible(false);
    }//GEN-LAST:event_OpenSalesClosePOActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
       String searchQuery = txtsearch.getText().trim(); // Get the search query from the text field
    DefaultTableModel model = (DefaultTableModel) ApprovePOTable.getModel();
    DefaultTableModel model2 = (DefaultTableModel) SalesTable1.getModel();
    boolean matchFound = false;

    // Decide which table to search
    if (ApprovePOTable.isShowing()) { // If ApprovePOTable is currently visible
        for (int i = 0; i < model.getRowCount(); i++) {
            String itemId = model.getValueAt(i, 0).toString(); // Get the Item ID and PO ID (assumed to be in the first column)

            if (itemId.equalsIgnoreCase(searchQuery)) {
                ApprovePOTable.setRowSelectionInterval(i, i); // Select the matching row
                ApprovePOTable.scrollRectToVisible(ApprovePOTable.getCellRect(i, 0, true)); // Scroll to make it visible
                matchFound = true;
                break;
            }
        }
    } else if (SalesTable1.isShowing()) { // If SalesTable is currently visible
        for (int i = 0; i < model2.getRowCount(); i++) {
            String itemId = model2.getValueAt(i, 0).toString(); // Get the Item ID and PO ID (assumed to be in the first column)

            if (itemId.equalsIgnoreCase(searchQuery)) {
                SalesTable1.setRowSelectionInterval(i, i); // Select the matching row
                SalesTable1.scrollRectToVisible(SalesTable1.getCellRect(i, 0, true)); // Scroll to make it visible
                matchFound = true;
                break;
            }
        }
    }

    // Display message if no match is found
    if (!matchFound) {
        JOptionPane.showMessageDialog(this, "Item not found in the visible table.");
    }
    }//GEN-LAST:event_SearchBtnActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        ListofReportsAM report = new ListofReportsAM();
        report.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        UserManagement manage = new UserManagement();
        manage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void FinancePageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinancePageActionPerformed
        FMHomePage openframe = new FMHomePage();
        openframe.setVisible(true);
    }//GEN-LAST:event_FinancePageActionPerformed

    private void SalesHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalesHomeActionPerformed
        SMHomePage openframe = new SMHomePage();
        openframe.setVisible(true);
    }//GEN-LAST:event_SalesHomeActionPerformed

    private void PurchasePageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PurchasePageActionPerformed
        PMHomePage openframe = new PMHomePage();
        openframe.setVisible(true);
    }//GEN-LAST:event_PurchasePageActionPerformed

    private void InventoryPageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InventoryPageActionPerformed
        IMHomePage openframe = new IMHomePage();
        openframe.setVisible(true);
    }//GEN-LAST:event_InventoryPageActionPerformed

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
    
    private void loadDailySalesTableFromFile() {
        
        
    DefaultTableModel model = (DefaultTableModel) SalesTable1.getModel();
        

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
            java.util.logging.Logger.getLogger(ListofReportsAM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListofReportsAM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListofReportsAM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListofReportsAM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListofReportsAM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable ApprovePOTable;
    private javax.swing.JButton FinancePage;
    private javax.swing.JButton InventoryPage;
    private javax.swing.JButton OpenPOCloseSales;
    private javax.swing.JButton OpenSalesClosePO;
    private javax.swing.JButton PurchasePage;
    private javax.swing.JButton SalesHome;
    private javax.swing.JTable SalesTable;
    private javax.swing.JTable SalesTable1;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JPanel Sidepane;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jscrollpanepo;
    private javax.swing.JScrollPane jscrollpanesales;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables
}
