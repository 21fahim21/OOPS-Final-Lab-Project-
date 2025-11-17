package MyFirstApp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();
        User currentUser = null;

        System.out.println("==== Welcome to Smart Grocery List Manager ====");
        while (currentUser == null) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (choice == 1) userManager.registerUser(username, password);
            else if (choice == 2) currentUser = userManager.loginUser(username, password);
            else System.out.println("Invalid option!");
        }

        GroceryListManager listManager = new GroceryListManager(currentUser.getUsername());

        while (true) {
            System.out.println("\n==== Grocery Menu ====");
            System.out.println("1. Add Item");
            System.out.println("2. View List");
            System.out.println("3. Mark/Unmark Purchased");
            System.out.println("4. Edit Item");
            System.out.println("5. Remove Item");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    listManager.addItem(name, qty, cat);
                }
                case 2 -> listManager.viewItems();
                case 3 -> {
                    listManager.viewItems();
                    System.out.print("Enter item number to mark/unmark: ");
                    int idx = sc.nextInt(); sc.nextLine();
                    listManager.markPurchased(idx - 1);
                }
                case 4 -> {
                    listManager.viewItems();
                    System.out.print("Enter item number to edit: ");
                    int idx = sc.nextInt(); sc.nextLine();
                    System.out.print("New name: ");
                    String name = sc.nextLine();
                    System.out.print("New quantity: ");
                    int qty = sc.nextInt(); sc.nextLine();
                    System.out.print("New category: ");
                    String cat = sc.nextLine();
                    listManager.editItem(idx - 1, name, qty, cat);
                }
                case 5 -> {
                    listManager.viewItems();
                    System.out.print("Enter item number to remove: ");
                    int idx = sc.nextInt(); sc.nextLine();
                    listManager.removeItem(idx - 1);
                }
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
}
