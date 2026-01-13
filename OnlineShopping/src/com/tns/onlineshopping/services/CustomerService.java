package com.tns.onlineshopping.services;

import java.util.ArrayList;
import java.util.List;

import com.tns.onlineshopping.entities.Customer;

public class CustomerService {
	private List<Customer> customerList = new ArrayList<>();
	
	public void addCustomer(Customer customer) {
		customerList.add(customer);
	}
	public Customer getCustomer(int userId) {
		return customerList.stream()
				.filter(customer -> customer.getUserId() == userId)
				.findFirst()
				.orElse(null);
	}
	public List<Customer> getCustomers(){
		return customerList;
	}
    public Customer getCustomerById(int customerId) {
        for (Customer customer : customerList) {
            if (customer.getUserId() == customerId) {
                return customer;
            }
        }
        return null;
    }
}
