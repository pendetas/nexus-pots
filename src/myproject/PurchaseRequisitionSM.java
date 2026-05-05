package myproject;

import java.io.IOException;

import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.FileReader;

import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import javax.swing.JTextField;

public class PurchaseRequisitionSM extends javax.swing.JFrame {
    
    private static int prCounter = 0;

    
    private DefaultTableModel tableModel;
    
    public PurchaseRequisitionSM() {
        initComponents();
    }
    
    public PurchaseRequisitionSM(JTextField txtclickeditem) {
        initComponents();
        this.setLocationRelativeTo(null);
        tableModel = new DefaultTableModel(new Object[]{"PR ID", "ITEM ID", "ITEM NAME", "SUPPLIERID", "SUPPLIERNAME","QUANTITY", "PRICE","ROLE","DATE"}, 0);       
        PRtable.setModel (tableModel);
        FileManager prManager = new FileManager();
        prManager.loadPRData(tableModel);
 
        
        LoadItemToTextField(txtclickeditem);
        
    }

private void LoadItemToTextField(JTextField txtclickeditem) {
        // Assuming jComboBox1 is the combo box in PurchaseRequisitionFeature
        txtpritem.setText(txtclickeditem.getText());
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtprice = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        Addbtn = new javax.swing.JButton();
        Deletebtn = new javax.swing.JButton();
        txtquantity = new javax.swing.JSpinner();
        jScrollPane1 = new javax.swing.JScrollPane();
        PRtable = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        txtdate = new com.toedter.calendar.JDateChooser();
        Updatebtn = new javax.swing.JButton();
        txtpritem = new javax.swing.JTextField();
        Sidepane2 = new javax.swing.JPanel();
        createPRbtn = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        ListofItemsBtn = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        DailySalesBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 0));

        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel2.setText("Create Purchase Requisition");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(263, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(251, 251, 251))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(43, 43, 43))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 880, 120));

        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText(" Date:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 410, 70, 20));

        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Item ID:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 410, 90, 20));

        txtprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpriceActionPerformed(evt);
            }
        });
        jPanel1.add(txtprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 440, 180, 30));

        jLabel9.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Price:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 410, 50, 20));

        Addbtn.setBackground(new java.awt.Color(255, 204, 0));
        Addbtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Addbtn.setText("Add");
        Addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddbtnActionPerformed(evt);
            }
        });
        jPanel1.add(Addbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 500, 120, 30));

        Deletebtn.setBackground(new java.awt.Color(255, 51, 0));
        Deletebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        Deletebtn.setText("Delete Row");
        Deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Deletebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 500, 120, 30));
        jPanel1.add(txtquantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 440, 180, 30));

        PRtable.setBackground(new java.awt.Color(204, 204, 204));
        PRtable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        PRtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PR ID", "Item ID", "Item Name", "Supplier ID", "Supplier Name", "Quantity", "Price", "Role", "Date"
            }
        ));
        PRtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PRtableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(PRtable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, 850, 250));

        jLabel10.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Quantity:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 410, 70, 20));
        jPanel1.add(txtdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 440, 180, 30));

        Updatebtn.setBackground(new java.awt.Color(255, 204, 0));
        Updatebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Updatebtn.setText("Update Row");
        Updatebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Updatebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 500, 120, 30));
        jPanel1.add(txtpritem, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, 170, 30));

        Sidepane2.setBackground(new java.awt.Color(51, 51, 51));
        Sidepane2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        createPRbtn.setBackground(new java.awt.Color(255, 204, 0));
        createPRbtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        createPRbtn.setText("Create PR");
        createPRbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createPRbtnActionPerformed(evt);
            }
        });
        Sidepane2.add(createPRbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 280, 350, -1));

        jButton14.setBackground(new java.awt.Color(255, 0, 51));
        jButton14.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("Log Out/Switch User");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        Sidepane2.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 310, 350, -1));

        ListofItemsBtn.setBackground(new java.awt.Color(255, 204, 0));
        ListofItemsBtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        ListofItemsBtn.setText("View List Of Items");
        ListofItemsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ListofItemsBtnActionPerformed(evt);
            }
        });
        Sidepane2.add(ListofItemsBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 220, 350, -1));

        jPanel6.setBackground(new java.awt.Color(102, 102, 102));
        jPanel6.setForeground(new java.awt.Color(204, 0, 51));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setBackground(new java.awt.Color(255, 255, 255));
        jLabel13.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("SALES MANAGER");
        jPanel6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, -1, 30));

        Sidepane2.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 340, 80));

        DailySalesBtn.setBackground(new java.awt.Color(255, 204, 0));
        DailySalesBtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        DailySalesBtn.setText("Daily Sales Entry");
        DailySalesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DailySalesBtnActionPerformed(evt);
            }
        });
        Sidepane2.add(DailySalesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 250, 350, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        Sidepane2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 390, 400, 280));

        jPanel1.add(Sidepane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpriceActionPerformed

    }//GEN-LAST:event_txtpriceActionPerformed

    private void AddbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddbtnActionPerformed

        String selectedItemId = txtpritem.getText();  // Get selected ITEMID
        String itemName = "";
        String supplierId = "";
        String supplierName = "";

        // Read item details from item.txt based on the selected ITEMID
        try (BufferedReader reader = new BufferedReader(new FileReader(AppPaths.dataFile("item.txt")))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] itemData = line.split(",");
                if (itemData[0].equals(selectedItemId)) {
                    itemName = itemData[1];  // ITEM Name
                    supplierId = itemData[2];  // Supplier ID
                    supplierName = itemData[3];  // Supplier Name

                    break;  // Exit loop once matching ITEMID is found
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Get other user input values for price, quantity, and date
        int quantity = (int) txtquantity.getValue();  // JSpinner value for quantity
        double price = Double.parseDouble(txtprice.getText().trim());  // JTextField value for price
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateformat.format(txtdate.getDate());  // JDateChooser value for date
        // Status application based on quantity
        String role = LoginManager.getCurrentID(); //get current userID from login

        // Generate a new PR ID (for example)
        String prId = generatePRID();

        PurchaseRequisition pr = new PurchaseRequisition(prId, selectedItemId, itemName, supplierId, supplierName, quantity, price, role ,txtdate.getDate());
        // Add a new row to the table with the collected data
        Object[] newRow = {
            prId, selectedItemId, itemName, supplierId, supplierName, quantity, price, role, date
        };
        tableModel.addRow(newRow);
        JOptionPane.showMessageDialog(this, "Purhase Requisition of " + selectedItemId + " has been Added successfully!");
        FileManager File = new FileManager();
        File.addRecord(pr);

    }//GEN-LAST:event_AddbtnActionPerformed

    private void DeletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeletebtnActionPerformed

        DefaultTableModel tablemodel = (DefaultTableModel) PRtable.getModel();
        int selectedRow = PRtable.getSelectedRow();

        if (selectedRow >= -1) {  // Ensure a row is selected
            FileManager fileManager = new FileManager();

            // Call the method from FileManager to delete the row and textfile
            fileManager.deleteRecord(selectedRow, tablemodel);
             

            JOptionPane.showMessageDialog(this, "Selected Purchase Requisition has been   deleted successfully!");
        } else {
            // If no row is selected, display a message
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        }

    }//GEN-LAST:event_DeletebtnActionPerformed

    private void PRtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PRtableMouseClicked
        int selectedRow = PRtable.getSelectedRow();
        tableModel = new DefaultTableModel(new Object[]{"PR ID", "ITEM ID", "ITEM NAME", "SUPPLIERID", "SUPPLIERNAME","QUANTITY", "PRICE","ROLE","DATE"}, 0);
        DefaultTableModel tblmodel = (DefaultTableModel) PRtable.getModel();

        String tblitemid = tblmodel.getValueAt(selectedRow, 1).toString(); // ITEM ID
        int tblquantity = Integer.parseInt(tblmodel.getValueAt(selectedRow, 5).toString()); // QUANTITY
        double tblprice = Double.parseDouble(tblmodel.getValueAt(selectedRow, 6).toString()); // PRICE
        String tbldate = tblmodel.getValueAt(selectedRow, 8).toString(); // DATE

        // Populate the input fields
        txtpritem.setText(tblitemid); // ITEM ID (Text Field)
        txtquantity.setValue(tblquantity); // QUANTITY (JSpinner)
        txtprice.setText(String.valueOf(tblprice)); // PRICE (Text Field)

        // Parse and set the date in JDateChooser
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = dateFormat.parse(tbldate); // Parse the string to a Date object
            txtdate.setDate(date); // Set the date in JDateChooser
        } catch (ParseException e) {
            e.printStackTrace(); // Handle the exception if parsing fails
        }

    }//GEN-LAST:event_PRtableMouseClicked

    private void UpdatebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdatebtnActionPerformed
        //DefaultTableModel tblmodel = (DefaultTableModel) PRtable.getModel();
        int selectedRow = PRtable.getSelectedRow(); // Store the selected row index

        if (PRtable.getSelectedRowCount() == 1) { // Ensure only one row is selected
            // Get user input for updated data (item ID, quantity, price, date)
            String itemid = txtpritem.getText(); // Example: Get the item ID from a text field
            int quantity = (int) txtquantity.getValue(); // Get quantity from JSpinner
            double price = Double.parseDouble(txtprice.getText().trim()); // Get price from JTextField
            SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
            String date = dateformat.format(txtdate.getDate()); // Get date from JDateChooser

            // Create an instance of FileManager and call modifyPRData
            FileManager fileManager = new FileManager();
            fileManager.updateRecord(selectedRow, itemid, quantity, price, date);
            //refresh the table data to reflect the changes
            fileManager.loadTableData(PRtable);
            JOptionPane.showMessageDialog(this, "Selected Purchase Requisition has been updated!");
        } else {
            if (PRtable.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty.");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a single row for update.");
            }
        }
        
    }//GEN-LAST:event_UpdatebtnActionPerformed

    private void createPRbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createPRbtnActionPerformed
        listofitemsSM listitem = new listofitemsSM ();
        listitem.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_createPRbtnActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        UserLogin login = new UserLogin ();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton14ActionPerformed

    private void ListofItemsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListofItemsBtnActionPerformed
        listofitemsSM listitem = new listofitemsSM ();
        listitem.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ListofItemsBtnActionPerformed

    private void DailySalesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DailySalesBtnActionPerformed
        DailySalesSM dailysales = new DailySalesSM ();
        dailysales.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_DailySalesBtnActionPerformed

 private  String generatePRID(){
    readLastPRID();
    prCounter++;
    return String.format("PR%03d", prCounter);
    }
    
    private void readLastPRID() {
        String filePath = AppPaths.dataFile("purchaserequisition.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String prId = line.split(",")[0]; // Assume PR ID is the first entry
                if (prId.startsWith("PR")) {
                    int currentId = Integer.parseInt(prId.replace("PR", "")); 
                    prCounter = Math.max(prCounter, currentId); 
                }
            }
        } catch (IOException | NumberFormatException e) {
            // For missing file or formatting issues, just start from 0
            prCounter = 0; // Initialize the counter
        }
    }
 
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        @Override
        public void run() {
            
            JTextField txtclickeditem = new JTextField(); // Create JTextField instance
            PurchaseRequisitionSM openframe = new PurchaseRequisitionSM(txtclickeditem); // Pass the JTextField instance
            openframe.setVisible(true);
        }
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Addbtn;
    private javax.swing.JButton DailySalesBtn;
    private javax.swing.JButton Deletebtn;
    private javax.swing.JButton ListofItemsBtn;
    private javax.swing.JTable PRtable;
    private javax.swing.JPanel Sidepane2;
    private javax.swing.JButton Updatebtn;
    private javax.swing.JButton createPRbtn;
    private javax.swing.JButton jButton14;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser txtdate;
    private javax.swing.JTextField txtprice;
    private javax.swing.JTextField txtpritem;
    private javax.swing.JSpinner txtquantity;
    // End of variables declaration//GEN-END:variables
}
