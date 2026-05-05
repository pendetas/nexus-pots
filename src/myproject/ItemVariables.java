/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myproject;



public class ItemVariables {
    
    private String itemId; // Field for Item ID
    private String itemName;
    private String supplierId;
    private String supplierName;
    private String quantity;
    private String status;

    // Constructor without itemId
    public ItemVariables( String itemId, String itemName, String supplierId, String supplierName, String quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.quantity = quantity;
        this.status = determineStatus(quantity);
    }
    public static String determineStatus(String quantity) {
        try {
            int qty = Integer.parseInt(quantity);
            return (qty < 100) ? "Low" : "In Stock";
        } catch (NumberFormatException e) {
            return "Invalid Quantity"; // Fallback if quantity is not a number
        }
    } 

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getSupplierId() { return supplierId; }
    public String getSupplierName() { return supplierName; }
    public String getQuantity() { return quantity; }
    public String getStatus() { return status; }
    
    public ItemDetails getItemDetails() {
        return new ItemDetails(this); // Pass this ItemVariables object to ItemDetails
    }
    
    
    
     
     
     
     
}

