package com.tns.onlineshopping.entities;

import java.util.List;

public class Order {

    private int orderId;
    private Customer customer;
    private List<ProductQuantityPair> products;
    private String status;
    private double totalAmount;
    private double discount;
    private double finalAmount;

    public Order(int orderId, Customer customer, List<ProductQuantityPair> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = products;
        this.status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }
    
    public void setOrderId(int orderId) {
    	this.orderId = orderId;
    }
    
    public Customer getCustomer() {
        return customer;
    }

    public List<ProductQuantityPair> getProducts() {
        return products;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Order ID: ").append(orderId);
        sb.append(", Customer: ").append(customer.getUsername());
        sb.append(", Status: ").append(status);
        sb.append("\n");

        for (ProductQuantityPair pair : products) {
            sb.append(" Product: ");
            sb.append(pair.getProduct().getName());
            sb.append(", Quantity: ");
            sb.append(pair.getQuantity());
            sb.append("\n");
        }

        sb.append(" Total Amount: ").append(totalAmount);
        sb.append("\n Discount: ").append(discount);
        sb.append("\n Final Amount: ").append(finalAmount);
        sb.append("\n");

        return sb.toString();
    }
}
