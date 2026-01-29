package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int quantity;
    
    public ShoppingCartItem() {
        this.itemName = "Nothing";
        this.itemCost = 0;
        this.quantity = 0;
    }
    public ShoppingCartItem(String itemName, double itemCost, int quantity) {
        this.itemName = itemName;
        this.itemCost = itemCost;
        this.quantity = quantity;
    }
    public void cartToString() {
        System.out.println("You have " + quantity + " of " + itemName + " for $" + itemCost + " each.");
    }
    public String getItemName() {
        return this.itemName;
    }
    public int getQuantity() {
        return this.quantity;
    }
    public double getCostOfOne() {
        return this.itemCost;
    }
    public double getTotalCost() {
        return this.itemCost * this.quantity;
    }
    public double getTotalWithTax() {
        return this.getTotalCost() * 1.12;
    }
    public double quantityToCostCalculator(int quantity) {
        return quantity * this.itemCost;
    }
    public boolean compareItemCost(ShoppingCartItem comparedItem) {
        if (this.getTotalCost() < comparedItem.getTotalCost()) {
            return true;
        }
        if (this.getTotalCost() > comparedItem.getTotalCost()) {
            return false;
        }
        // If they're the same price, we have nothing that handles them being the same price. For now, I'm just returning false
        return false;
    }
    public ShoppingCartItem copyCart() {
        return this;
    }
}
