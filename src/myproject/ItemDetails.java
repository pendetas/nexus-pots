/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myproject;

/**
 *
 * @author Project Contributor
 */
public class ItemDetails {
    private ItemVariables itemVariables; // Composition: ItemDetails has ItemVariables

    // Constructor for ItemDetails takes an ItemVariables object
    public ItemDetails(ItemVariables itemVariables) {
        this.itemVariables = itemVariables;
    }

    // Getters for accessing ItemVariables data
    public String getItemId() {
        return itemVariables.getItemId();
    }

    public String getItemName() {
        return itemVariables.getItemName();
    }

    public String getSupplierId() {
        return itemVariables.getSupplierId();
    }
    
    public String getSupplierName() {
        return itemVariables.getSupplierName();
    }

    public String getQuantity() {
        return itemVariables.getQuantity();
    }

    public String getStatus() {
        return itemVariables.getStatus();
    }
}
