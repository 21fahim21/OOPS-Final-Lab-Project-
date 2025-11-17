package MyFirstApp;

import java.io.*;
import java.util.*;

public class GroceryListManager {
    private final List<GroceryItem> groceryList;
    private final String filename;

    public GroceryListManager(String username) {
        this.filename = "grocery_" + username + ".txt";
        this.groceryList = new ArrayList<>();
        loadList();
    }

    public void addItem(String name, int quantity, String category) {
        groceryList.add(new GroceryItem(name, quantity, category));
        saveList();
        System.out.println("Item added successfully!");
    }

    public void viewItems() {
        if (groceryList.isEmpty()) {
            System.out.println("Your grocery list is empty.");
            return;
        }
        System.out.println("\n--- Grocery List ---");
        for (int i = 0; i < groceryList.size(); i++) {
            System.out.println((i + 1) + ". " + groceryList.get(i));
        }
    }

    public void markPurchased(int index) {
        if (index >= 0 && index < groceryList.size()) {
            GroceryItem item = groceryList.get(index);
            item.setPurchased(!item.isPurchased());
            saveList();
            System.out.println("Item marked as " + (item.isPurchased() ? "purchased." : "not purchased."));
        } else {
            System.out.println("Invalid item index.");
        }
    }

    public void editItem(int index, String newName, int newQuantity, String newCategory) {
        if (index >= 0 && index < groceryList.size()) {
            GroceryItem item = groceryList.get(index);
            item.setName(newName);
            item.setQuantity(newQuantity);
            item.setCategory(newCategory);
            saveList();
            System.out.println("Item updated successfully!");
        } else {
            System.out.println("Invalid item index.");
        }
    }

    public void removeItem(int index) {
        if (index >= 0 && index < groceryList.size()) {
            groceryList.remove(index);
            saveList();
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Invalid item index.");
        }
    }

    private void loadList() {
        groceryList.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                GroceryItem item = GroceryItem.fromFileString(line);
                if (item != null) groceryList.add(item);
            }
        } catch (IOException ignored) {}
    }

    private void saveList() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (GroceryItem item : groceryList) {
                writer.write(item.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving list: " + e.getMessage());
        }
    }
}
