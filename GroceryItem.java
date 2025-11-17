package MyFirstApp;

import java.io.Serializable;

public class GroceryItem implements Serializable {
    private String name;
    private int quantity;
    private String category;
    private boolean purchased;

    public GroceryItem(String name, int quantity, String category) {
        this.name = name;
        this.quantity = quantity;
        this.category = category;
        this.purchased = false;
    }

    public boolean isPurchased() {
        return purchased;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }

    @Override
    public String toString() {
        return String.format("%s | Qty: %d | Category: %s | %s",
                name, quantity, category, (purchased ? "✅ Purchased" : "🛒 Pending"));
    }

    public String toFileString() {
        return name + "," + quantity + "," + category + "," + purchased;
    }

    public static GroceryItem fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            GroceryItem item = new GroceryItem(parts[0],
                    Integer.parseInt(parts[1]),
                    parts[2]);
            item.setPurchased(Boolean.parseBoolean(parts[3]));
            return item;
        }
        return null;
    }
}
