package util;

public class Menu {

    public static void mainMenu() {

        System.out.println("\n======================================");
        System.out.println(" SMARTMART SALES & INVENTORY SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Customer Management");
        System.out.println("2. Product Management");
        System.out.println("3. Order Management");
        System.out.println("4. Reports");
        System.out.println("5. Exit");
        System.out.println("======================================");
        System.out.print("Enter your choice: ");
    }

    public static void customerMenu() {

        System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
        System.out.println("1. Add Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. Search Customer");
        System.out.println("5. View All Customers");
        System.out.println("6. Back");
        System.out.println("=========================================");
        System.out.print("Enter your choice: ");
    }

    public static void productMenu() {

        System.out.println("\n========== PRODUCT MANAGEMENT ==========");
        System.out.println("1. Add Product");
        System.out.println("2. Update Product");
        System.out.println("3. Delete Product");
        System.out.println("4. Search Product");
        System.out.println("5. View All Products");
        System.out.println("6. Back");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }
    public static void orderMenu() {

        System.out.println("\n=========== ORDER MANAGEMENT ===========");
        System.out.println("1. Create Order");
        System.out.println("2. Back");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public static void reportMenu() {

        System.out.println("\n=============== REPORTS ================");
        System.out.println("1. Total Sales");
        System.out.println("2. Best Selling Product");
        System.out.println("3. Customer Purchase Report");
        System.out.println("4. Customers Without Orders");
        System.out.println("5. Top Customers");
        System.out.println("6. Back");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

}