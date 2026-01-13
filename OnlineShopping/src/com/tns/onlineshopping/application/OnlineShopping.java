package com.tns.onlineshopping.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tns.onlineshopping.entities.Admin;
import com.tns.onlineshopping.entities.Customer;
import com.tns.onlineshopping.entities.Order;
import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.entities.ProductQuantityPair;
import com.tns.onlineshopping.services.AdminService;
import com.tns.onlineshopping.services.CustomerService;
import com.tns.onlineshopping.services.OrderService;
import com.tns.onlineshopping.services.ProductService;

public class OnlineShopping {

    private static ProductService productService = new ProductService();
    private static CustomerService customerService = new CustomerService();
    private static OrderService orderService = new OrderService();
    private static AdminService adminService = new AdminService();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
        	System.out.println("URBAN BASKET");
            System.out.println("\n1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                // ================= ADMIN MODULE =================
                case 1:
                    int adminChoice;
                    do {
                    	System.out.println("\n URBAN BASKET");
                        System.out.println("\nAdmin Menu:");
                        System.out.println("1. Add Product");
                        System.out.println("2. Remove Product");
                        System.out.println("3. View Products");
                        System.out.println("4. Create Admin");
                        System.out.println("5. View Admins");
                        System.out.println("6. Update Order Status");
                        System.out.println("7. View Orders");
                        System.out.println("8. Return");
                        System.out.print("Choose an option: ");

                        adminChoice = scanner.nextInt();

                        switch (adminChoice) {
                            case 1:
                                addProduct(scanner);
                                break;
                            case 2:
                                removeProduct(scanner);
                                break;
                            case 3:
                                viewProducts();
                                break;
                            case 4:
                                createAdmin(scanner);
                                break;
                            case 5:
                                viewAdmins();
                                break;
                            case 6:
                                updateOrderStatus(scanner);
                                break;
                            case 7:
                                viewOrders();
                                break;
                            case 8:
                                System.out.println("Exiting Admin...");
                                break;
                            default:
                                System.out.println("Invalid choice! Please try again.");
                        }
                    } while (adminChoice != 8);
                    break;

                // ================= CUSTOMER MODULE =================
                case 2:
                    int customerChoice;
                    do {
                    	System.out.println("\n WELCOME TO URBAN BASKET");
                        System.out.println("\nCustomer Menu:");
                        System.out.println("1. Create Customer");
                        System.out.println("2. View Customers");
                        System.out.println("3. Place Order");
                        System.out.println("4. View Orders");
                        System.out.println("5. View Products");
                        System.out.println("6. Return");
                        System.out.print("Choose an option: ");

                        customerChoice = scanner.nextInt();

                        switch (customerChoice) {
                            case 1:
                                createCustomer(scanner);
                                break;
                            case 2:
                                viewCustomers();
                                break;
                            case 3:
                                placeOrder(scanner);
                                break;
                            case 4:
                                viewOrders();
                                break;
                            case 5:
                                viewProducts();
                                break;
                            case 6:
                                System.out.println("Exiting Customer Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice! Please try again.");
                        }
                    } while (customerChoice != 6);
                    break;

                // ================= EXIT =================
                case 3:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // ================= METHODS =================

    private static void addProduct(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();

        System.out.print("Enter Product Name: ");
        String name = scanner.next();

        System.out.print("Enter Product Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stockQuantity = scanner.nextInt();

        Product product = new Product(productId, name, price, stockQuantity);
        productService.addProduct(product);

        System.out.println("Product added successfully!");
    }

    private static void removeProduct(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();

        productService.removeProduct(productId);
        System.out.println("Product removed successfully!");
    }

    private static void viewProducts() {

        List<Product> products = productService.getProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);

            // 🔔 LOW STOCK ALERT
            if (product.getStockQuantity() <= 5) {
                System.out.println("⚠ LOW STOCK ALERT: Only "
                        + product.getStockQuantity()
                        + " items left for " + product.getName());
            }

            System.out.println("--------------------------------");
        }

        System.out.println("Press Enter to continue...");
        try {
            System.in.read();
        } catch (Exception e) {
            // ignore
        }
    }


    private static void createAdmin(Scanner scanner) {
        System.out.print("Enter Admin ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter Username: ");
        String username = scanner.next();

        System.out.print("Enter Email: ");
        String email = scanner.next();

        Admin admin = new Admin(id, username, email);
        adminService.addAdmin(admin);

        System.out.println("Admin created successfully!");
    }

    private static void viewAdmins() {
        for (Admin admin : adminService.getAdmins()) {
            System.out.println(admin);
        }
    }

    private static void createCustomer(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter Username: ");
        String username = scanner.next();

        System.out.print("Enter Email: ");
        String email = scanner.next();

        System.out.print("Enter Address: ");
        String address = scanner.next();

        Customer customer = new Customer(id, username, email, address);
        customerService.addCustomer(customer);

        System.out.println("Customer created successfully!");
    }

    private static void viewCustomers() {
        for (Customer customer : customerService.getCustomers()) {
            System.out.println(customer);
        }
    }

    private static void placeOrder(Scanner scanner) {

        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();

        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Invalid Customer ID");
            return;
        }

        List<ProductQuantityPair> items = new ArrayList<>();

        while (true) {
            System.out.print("Enter Product ID to add (-1 to finish): ");
            int productId = scanner.nextInt();

            if (productId == -1)
                break;

            Product product = productService.getProductById(productId);
            if (product == null) {
                System.out.println("Invalid Product ID");
                continue;
            }

            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();

            items.add(new ProductQuantityPair(product, quantity));
        }

        scanner.nextLine(); // clear buffer
        System.out.print("Enter Coupon Code (or press Enter to skip): ");
        String coupon = scanner.nextLine();

        Order order = new Order(0, customer, items);
        orderService.placeOrder(order, coupon);
    }

    private static void updateOrderStatus(Scanner scanner) {
        System.out.print("Enter Order ID: ");
        int orderId = scanner.nextInt();

        System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
        String status = scanner.next();

        orderService.updateOrderStatus(orderId, status);
    }

    private static void viewOrders() {

        List<Order> orders = orderService.getOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        else {
        for (Order order : orders) {
            System.out.println(order);
        }
    }
    }
}
