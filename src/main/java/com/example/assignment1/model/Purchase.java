package com.example.assignment1.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Purchase implements Serializable {
    private static final long serialVersionUID = 1L;

    private Customer customer;
    private Product product;
    private int quantity;
    private LocalDate purchaseDate;

    public Purchase(Customer customer, Product product, int quantity, LocalDate purchaseDate) {
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.purchaseDate = purchaseDate;
    }

    public Customer getCustomer() { return customer; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public LocalDate getPurchaseDate() { return purchaseDate; }

    public String toLongString() {
        String formattedCustomer = String.format("%-40s", customer.getName());
        String formattedProduct = String.format("%-40s", product.getName());
        String formattedQuantity = String.format("%-15s", quantity);
        String formattedDate = String.format("%-15s", purchaseDate);
        return formattedCustomer + " | " + formattedProduct + " | " +
                formattedQuantity + " | " + formattedDate + "\n";
    }
}

