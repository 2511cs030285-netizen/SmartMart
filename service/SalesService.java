package service;

import dao.CustomerDao;
import dao.OrderDao;
import dao.ProductDao;
import java.util.Scanner;
import model.Product;
import model.customer;

public class SalesService {

    private CustomerDao customerDao;
    private ProductDao productDao;
    private OrderDao orderDao;
    private Scanner scanner;

    public SalesService() {
        customerDao = new CustomerDao();
        productDao = new ProductDao();
        orderDao = new OrderDao();
        scanner = new Scanner(System.in);
    }
    public void addCustomer() {

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        customer customer = new customer(name, phone, email, city);

        customerDao.addCustomer(customer);
    }

    public void updateCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        customer customer = new customer(id, name, phone, email, city);

        customerDao.updateCustomer(customer);
    }

    public void deleteCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();

        customerDao.deleteCustomer(id);
    }

    public void searchCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();

        customerDao.searchCustomer(id);
    }

    public void viewCustomers() {
        customerDao.viewAllCustomers();
    }


    public void addProduct() {

        scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Stock: ");
        int stock = scanner.nextInt();

        Product product = new Product(name, category, price, stock);

        productDao.addProduct(product);
    }

    public void updateProduct() {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Stock: ");
        int stock = scanner.nextInt();

        Product product = new Product(id, name, category, price, stock);

        productDao.updateProduct(product);
    }

    public void deleteProduct() {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();

        productDao.deleteProduct(id);
    }

    public void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();

        productDao.searchProduct(id);
    }

    public void viewProducts() {
        productDao.viewAllProducts();
    }


    public void createOrder() {

        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();

        int orderId = orderDao.createOrder(customerId);

        if (orderId == -1) {
            System.out.println("Order creation failed.");
            return;
        }

        while (true) {

            System.out.print("Enter Product ID: ");
            int productId = scanner.nextInt();

            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Enter Product Price: ");
            double price = scanner.nextDouble();

            orderDao.addOrderItem(orderId, productId, quantity, price);

            System.out.print("Add another product? (Y/N): ");
            String choice = scanner.next();

            if (!choice.equalsIgnoreCase("Y")) {
                break;
            }
        }

        double total = orderDao.calculateBill(orderId);

        System.out.println("\nTotal Bill: $" + total);

        orderDao.printInvoice(orderId);
    }

}