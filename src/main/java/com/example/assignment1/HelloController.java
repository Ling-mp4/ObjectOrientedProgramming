package com.example.assignment1;

import com.example.assignment1.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;


public class HelloController {
    private final ObservableList<Customer> customers = FXCollections.observableArrayList();
    private final ObservableList<Product> products = FXCollections.observableArrayList();
    private final ObservableList<Purchase> purchases = FXCollections.observableArrayList();
    private HelloView helloView;

    public void setView(HelloView _helloView) {
        this.helloView = _helloView;
    }
    public void initialize() {
        loadData();
        helloView.refreshComboBoxes(customers, products);
    }

    public void addCustomer(String name, String email, String dob) {
        if (name.isEmpty() || email.isEmpty() || dob.isEmpty()) {
           helloView.showMessage("Please fill in all fields!", "Customer");
           return;
        }
        if(!dob.matches("^\\d{2}/\\d{2}/\\d{4}$")) {
            helloView.showMessage("Please enter a valid Date of Birth (dd/MM/yyyy)!)", "Customer");
            return;
        }
        customers.add(new Customer(name, email, dob));
        helloView.refreshComboBoxes(customers,products);
        helloView.clearCustomerFields();
    }
    public void removeCustomer(int id) {
        Customer customer = findCustomerById(id);
        if (customer == null) {
            helloView.showMessage("Customer not found", "Customer");
            return;
        }
        customers.remove(customer);
        helloView.refreshComboBoxes(customers, products);
        helloView.clearCustomerFields();
    }

    public void addProduct(String name, String _stock, String _price) {
        if (name.isEmpty() || _stock.isEmpty() || _price.isEmpty()) {
            helloView.showMessage("Please fill in all fields!", "Maintenance");
            return;
        }

        try {
            int stock = Integer.parseInt(_stock);
            double price = Double.parseDouble(_price);
            if (stock < 0 || price < 0) {
                helloView.showMessage("Stock and price must be positive!", "Maintenance");
                return;
            }
            products.add(new Product(name, stock, price));
            helloView.refreshComboBoxes(customers, products);
            helloView.clearProductFields();
        }
        catch (NumberFormatException e) {
            helloView.showMessage("Invalid number format for stock/price", "Maintenance");

        }
    }
    public void removeProduct(int id) {
        Product product = findProductById(id);
        if (product == null) {
            helloView.showMessage("Product not found", "Maintenance");
            return;
        }
        products.remove(product);
        helloView.clearProductFields();
    }

    public void addPurchase(Customer customer, Product product, int quantity) {
        if (product.getStock() < quantity) {
            helloView.showMessage("Not enough stock available", "Maintenance");
            return;
        }
        purchases.add(new Purchase(customer, product,quantity, LocalDate.now()));
        product.setStock(product.getStock() - quantity);
        helloView.clearPurchaseFields();
    }
    private Customer findCustomerById(int id) {
        for (Customer customer : customers) {
            if (id == customer.getId()) {
                return customer;
            }
        }
        return null;
    }
    private Product findProductById(int id) {
        for (Product product : products) {
            if (id == product.getId()) {
                return product;
            }
        }
        return null;
    }

    public void saveData() {
        String filePath = "data.ser";
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(new ArrayList<>(customers));
            out.writeObject(new ArrayList<>(products));
            out.writeObject(new ArrayList<>(purchases));
            helloView.showMessage("Data saved!", "All");
        } catch (IOException e) {
            helloView.showMessage("Error saving data " + e.getMessage(), "All");
        }
    }
    @SuppressWarnings("unchecked")
    public void loadData(){
        String filePath = "data.ser";
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            customers.setAll((ArrayList<Customer>) in.readObject());
            products.setAll((ArrayList<Product>) in.readObject());
            purchases.setAll((ArrayList<Purchase>) in.readObject());
            helloView.showMessage("Data loaded!", "All");

        }
        catch (IOException | ClassNotFoundException e){
            helloView.showMessage("Error loading data: " + e.getMessage(), "All");
        }
    }
    public void sortByName() {
        purchases.sort(Comparator.comparing(p -> p.getCustomer().getName(), String.CASE_INSENSITIVE_ORDER));
        helloView.refreshPurchaseList(purchases);
    }

    public void sortByDate() {
        purchases.sort(Comparator.comparing(Purchase::getPurchaseDate));
        helloView.refreshPurchaseList(purchases);
    }

    public ObservableList<Customer> getCustomers() { return customers; }
    public ObservableList<Product> getProducts() { return products; }
    public ObservableList<Purchase> getPurchases() { return purchases; }


}

// Unable to show sortByDate, cannot edit data.ser file to change dates
