/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package myproject;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Project Contributor
 */
public interface PMFileOperation {
    void addRecordPM(PurchaseRequisition pr);
    void updateRecordPM(int selectedRow, String itemid, int quantity, double price, String date);
    void deleteRecordPM(int selectedRow, DefaultTableModel tableModel);
}
