/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package myproject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class PurchaseRequisitionPM extends javax.swing.JFrame {
    
    private static int prCounter = 0;
    private DefaultTableModel tableModel;
    /**
     * Creates new form PurchaseRequisitionPM
     */
    public PurchaseRequisitionPM(JTextField txtclickeditem) {
        initComponents();
        this.setLocationRelativeTo(null);
        tableModel = new DefaultTableModel(new Object[]{"PR ID", "ITEM ID", "ITEM NAME", "SUPPLIERID", "SUPPLIERNAME","QUANTITY", "PRICE","ROLE","DATE"}, 0);       
        PRtable.setModel (tableModel);
 
        loadPRdata();
        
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
        SearchBtn = new javax.swing.JButton();
        Sidepane = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        txtprice = new javax.swing.JTextField();
        txtSearch = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 550));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 0));

        jLabel2.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel2.setText("Create Purchase Requisition");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(272, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(242, 242, 242))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(44, 44, 44))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, -1, 880, 120));

        jLabel5.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText(" Date:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 430, 70, 30));

        jLabel6.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Item ID:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 430, 90, 20));

        jLabel9.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Price:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 420, 50, 40));

        Addbtn.setBackground(new java.awt.Color(255, 204, 0));
        Addbtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Addbtn.setText("Add");
        Addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddbtnActionPerformed(evt);
            }
        });
        jPanel1.add(Addbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 520, 140, 30));

        Deletebtn.setBackground(new java.awt.Color(255, 51, 0));
        Deletebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        Deletebtn.setText("Delete Row");
        Deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Deletebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 520, 140, 30));
        jPanel1.add(txtquantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 460, 140, 30));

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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 180, 820, 240));

        jLabel10.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Quantity :");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 420, 70, 40));
        jPanel1.add(txtdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 460, 140, 30));

        Updatebtn.setBackground(new java.awt.Color(255, 204, 0));
        Updatebtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        Updatebtn.setText("Update Row");
        Updatebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Updatebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 520, 140, 30));

        txtpritem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpritemActionPerformed(evt);
            }
        });
        jPanel1.add(txtpritem, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 460, 140, 30));

        SearchBtn.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        SearchBtn.setText("Search");
        SearchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBtnActionPerformed(evt);
            }
        });
        jPanel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 140, 140, 30));

        Sidepane.setBackground(new java.awt.Color(51, 51, 51));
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

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Sitka Text", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("PURCHASE MANAGER");
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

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

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/N_X_U_S-removebg-preview.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        Sidepane.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 410, 390, 240));

        jButton8.setBackground(new java.awt.Color(255, 204, 0));
        jButton8.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jButton8.setText("View List of Supplier");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        Sidepane.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 340, -1));

        jPanel1.add(Sidepane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 570));

        txtprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpriceActionPerformed(evt);
            }
        });
        jPanel1.add(txtprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 460, 140, 30));

        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 140, 140, 30));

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
       
        String role = LoginManager.getCurrentID();

        // Generate a new PR ID (for example)
        String prId = generatePRID();
        
        PurchaseRequisition pr = new PurchaseRequisition(prId, selectedItemId, itemName, supplierId, supplierName, quantity, price, role ,txtdate.getDate());
        // Add a new row to the table with the collected data
        Object[] newRow = {
            prId, selectedItemId, itemName, supplierId, supplierName, quantity, price, role, date
        };
        tableModel.addRow(newRow);
        FileManager fm = new FileManager();
        fm.addRecordPM(pr);
    }//GEN-LAST:event_AddbtnActionPerformed

    private void DeletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeletebtnActionPerformed

        DefaultTableModel tablemodel = (DefaultTableModel) PRtable.getModel();
        int selectedRow = PRtable.getSelectedRow();

        if (PRtable.getSelectedRowCount() == 1) {
            // If a single row is selected then delete
            // Get the file path
            String filePath = AppPaths.dataFile("purchaserequisition.txt");
            
            FileManager fm = new FileManager();
            fm.deleteRecordPM(selectedRow, tablemodel);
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
        DefaultTableModel tblmodel = (DefaultTableModel) PRtable.getModel();
        int selectedRow = PRtable.getSelectedRow(); // Store the selected row index

        if (PRtable.getSelectedRowCount() == 1) { // If a single row is selected, then update
            // Retrieve data from the UI components
            String itemid = txtpritem.getText(); // ITEM ID
            int quantity = (Integer) txtquantity.getValue(); // QUANTITY
            double price = Double.parseDouble(txtprice.getText()); // PRICE
            SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
            String date = dateformat.format(txtdate.getDate()); // DATE

            // Update the JTable model
            tblmodel.setValueAt(itemid, selectedRow, 1); // ITEM ID
            tblmodel.setValueAt(quantity, selectedRow, 5); // QUANTITY
            tblmodel.setValueAt(price, selectedRow, 6); // PRICE
            tblmodel.setValueAt(date, selectedRow, 8); // DATE

            JOptionPane.showMessageDialog(this, "Update Successfully!");

            //----------MODIFY DATA WITHIN THE TEXT FILE FUNCTION--------------//
            String filePath = AppPaths.dataFile("purchaserequisition.txt");
            
            FileManager fm = new FileManager();
            fm.updateRecordPM(selectedRow, itemid, quantity, price, date);
            
            /*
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
                JOptionPane.showMessageDialog(this, "Error reading or writing to file.");
            }
            */
        } else {
            if (PRtable.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a single row for update");
            }
        }
    }//GEN-LAST:event_UpdatebtnActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
         String searchQuery = txtSearch.getText().trim();  // Get the search query from the text field
        DefaultTableModel model = (DefaultTableModel) PRtable.getModel();
        boolean matchFound = false;

        // Loop through the rows of the table to search for the item
        for (int i = 0; i < model.getRowCount(); i++) {
            String itemId = model.getValueAt(i, 0).toString();  // Get the Item ID (assumed to be in the first column)

            // Check if the search query matches the Item ID
            if (itemId.equalsIgnoreCase(searchQuery)) {
                // Select the matching row
                PRtable.setRowSelectionInterval(i, i);

                // Scroll the table to make the selected row visible
                PRtable.scrollRectToVisible(PRtable.getCellRect(i, 0, true));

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

    private void txtpritemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpritemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtpritemActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        ListofSupplierPM supplier = new ListofSupplierPM();
        supplier.setVisible(true);
        this.dispose();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

        private void loadPRdata() {
        String filePath = AppPaths.dataFile("purchaserequisition.txt"); 
        
        DefaultTableModel tblmodel = (DefaultTableModel)PRtable.getModel();
        //tableModel.setRowCount(0);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue; 
            }
            String[] data = line.split(","); 

            
            if (data.length == 9) { 
                tblmodel.addRow(data); // 
            }
        }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
    
        
    }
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
     /*
    private void writeDataToFile(String prId,String selectedItemId, String itemName, String supplierId,String supplierName, int quantity, double price, String role, String date) {
       
    File file = new File(AppPaths.dataFile("purchaserequisition.txt"));

    try (PrintWriter output = new PrintWriter(new FileWriter(file, true))) {
        // Write data to the file
        output.println(prId + "," + selectedItemId + "," + itemName + "," + supplierId + "," + supplierName +","+quantity+"," + price+"," + role +","+date);
        output.flush();
    } catch (IOException e) {
       handleError(e);
    }
    }
    */
    
    private void handleError (IOException e){
        System.err.println("an error occured:"+ e.getMessage());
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
            java.util.logging.Logger.getLogger(PurchaseRequisitionPM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PurchaseRequisitionPM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PurchaseRequisitionPM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PurchaseRequisitionPM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Addbtn;
    private javax.swing.JButton Deletebtn;
    private javax.swing.JTable PRtable;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JPanel Sidepane;
    private javax.swing.JButton Updatebtn;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtSearch;
    private com.toedter.calendar.JDateChooser txtdate;
    private javax.swing.JTextField txtprice;
    private javax.swing.JTextField txtpritem;
    private javax.swing.JSpinner txtquantity;
    // End of variables declaration//GEN-END:variables
}
