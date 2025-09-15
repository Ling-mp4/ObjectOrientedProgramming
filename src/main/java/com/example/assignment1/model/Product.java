package com.example.assignment1.model;

import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int idCounter = 1;
    private final int id;
    private String name;
    private int stock;
    private double price;

    public Product(String name, int stock, double price) {
        this.id = idCounter++;
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public double getPrice() {
        return price;
    }


    // For display in ComboBox
    @Override
    public String toString() {
        return name;
    }

    public String toLongString(){
        String formattedId = String.format("%-5s", id);
        String formattedName = String.format("%-40s", name);
        String formattedStock = String.format("%-10s", stock);
        String formattedPrice = String.format("€%-20s", price);

        return formattedId + " | " + formattedName + " | " + formattedStock + " | " + formattedPrice + "\n";
    }
}
