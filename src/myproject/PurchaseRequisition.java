package myproject;

import java.util.Date;

public class PurchaseRequisition {
    private String prId;
    private String itemId;
    private String itemName;
    private String supplierId;
    private String supplierName;
    private int quantity;
    private double price;
    private String role;
    private Date date;

    // Constructor
    public PurchaseRequisition(String prId, String itemId, String itemName, String supplierId, String supplierName,
                               int quantity, double price, String role, Date date) {
        this.prId = prId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.quantity = quantity;
        this.price = price;
        this.role = role;
        this.date = date;
    }

    // Getters and Setters
    public String getPrId() {
        return prId;
    }

    public void setPrId(String prId) {
        this.prId = prId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
