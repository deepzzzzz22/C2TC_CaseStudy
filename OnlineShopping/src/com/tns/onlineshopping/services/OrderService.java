package com.tns.onlineshopping.services;

import java.util.ArrayList;
import java.util.List;

import com.tns.onlineshopping.entities.Order;
import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.entities.ProductQuantityPair;

public class OrderService {

    private List<Order> orderList = new ArrayList<>();
    private static int orderCounter = 1;

    public OrderService() {
    }

    // ================= PLACE ORDER WITH COUPON =================
    public void placeOrder(Order order, String couponCode) {

        double totalAmount = 0;

        for (ProductQuantityPair pair : order.getProducts()) {
            Product product = pair.getProduct();
            int quantity = pair.getQuantity();

            if (product.getStockQuantity() < quantity) {
                System.out.println("Insufficient stock for product: " + product.getName());
                return;
            }

            totalAmount += product.getPrice() * quantity;
        }

        double discount = applyCoupon(couponCode, totalAmount);
        double finalAmount = totalAmount - discount;

        order.setOrderId(orderCounter++);
        order.setTotalAmount(totalAmount);
        order.setDiscount(discount);
        order.setFinalAmount(finalAmount);
        order.setStatus("Pending");

        orderList.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Total Amount : " + totalAmount);
        System.out.println("Discount     : " + discount);
        System.out.println("Final Amount : " + finalAmount);
    }

    // ================= UPDATE ORDER STATUS =================
    public void updateOrderStatus(int orderId, String status) {

        Order order = getOrder(orderId);

        if (order == null) {
            System.out.println("Invalid Order ID");
            return;
        }

        // COMPLETED → reduce stock
        if ("Completed".equalsIgnoreCase(status)
                && "Pending".equalsIgnoreCase(order.getStatus())) {

            for (ProductQuantityPair pair : order.getProducts()) {
                Product product = pair.getProduct();
                int quantity = pair.getQuantity();

                if (product.getStockQuantity() >= quantity) {
                    product.setStockQuantity(product.getStockQuantity() - quantity);
                } else {
                    System.out.println("Insufficient stock for product: " + product.getName());
                    return;
                }
            }
            order.setStatus("Completed");
        }

        // CANCELLED → restore stock
        else if ("Cancelled".equalsIgnoreCase(status)
                && ("Completed".equalsIgnoreCase(order.getStatus())
                || "Pending".equalsIgnoreCase(order.getStatus()))) {

            for (ProductQuantityPair pair : order.getProducts()) {
                Product product = pair.getProduct();
                int quantity = pair.getQuantity();
                product.setStockQuantity(product.getStockQuantity() + quantity);
            }
            order.setStatus("Cancelled");
        }

        // DELIVERED → no stock change
        else if ("Delivered".equalsIgnoreCase(status)
                && "Completed".equalsIgnoreCase(order.getStatus())) {

            order.setStatus("Delivered");
        }

        else {
            System.out.println("Invalid status transition");
            return;
        }

        System.out.println("Order status updated to: " + status);
    }

    // ================= APPLY COUPON =================
    private double applyCoupon(String couponCode, double total) {

        if (couponCode == null) {
            return 0;
        }

        switch (couponCode.toUpperCase()) {
            case "SAVE10":
                return total * 0.10;
            case "SAVE20":
                return total * 0.20;
            case "FLAT100":
            	return 100;
            case "BIG10":
            	return 1000;
            default:
                System.out.println("Invalid Coupon Code");
                return 0;
        }
    }

    // ================= GET ORDER =================
    public Order getOrder(int orderId) {
        return orderList.stream()
                .filter(order -> order.getOrderId() == orderId)
                .findFirst()
                .orElse(null);
    }

    // ================= GET ALL ORDERS =================
    public List<Order> getOrders() {
        return orderList;
    }
}
