
package myproject;

import javax.swing.table.DefaultTableModel;
public interface FileOperation {
    void addRecord(PurchaseRequisition pr);
    void updateRecord(int selectedRow, String itemid, int quantity, double price, String date);
    void deleteRecord(int selectedRow, DefaultTableModel tableModel);
}



