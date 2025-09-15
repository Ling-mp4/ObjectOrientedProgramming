package com.example.assignment1.model;

import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int idCounter = 1;
    private final int id;
    private String name;
    private String email;
    private String dob;

    public Customer(String name, String email, String dob) {
        this.id = idCounter++;
        this.name = name;
        this.email = email;
        this.dob = dob;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getDob() {
        return dob;
    }

    // For display in ComboBox
    @Override
    public String toString() {
        return name;
    }

    public String toLongString(){
        String formattedId = String.format("%-5s", id);
        String formattedName = String.format("%-40s", name);
        String formattedEmail = String.format("%-50s", email);
        String formattedDob = String.format("%-15s", dob);

        return formattedId + " | " + formattedName + " | " + formattedEmail + " | " + formattedDob + "\n";
   }
}

