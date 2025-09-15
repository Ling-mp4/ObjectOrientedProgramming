package com.example.assignment1;

import com.example.assignment1.model.Customer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Comparator;


public class CustomerTest {

    @Test
    public void testCustomerNameIntegrity() {
        Customer customer = new Customer("Arthur Ryskulov", "R00244527@mymtu.ie", "21/08/2004");

        assertNotNull(customer.getName(), "Customer name should not be null");
        assertFalse(customer.getName().isEmpty(), "Customer name should not be empty");
    }

    @Test
    public void testSortCustomersByName() {
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer("Arthur", "R00244527@mymtu.ie", "21/08/2004"));
        customers.add(new Customer("John", "john@example.com", "12/12/1212"));
        customers.add(new Customer("Bob", "bob@example.com", "12/12/1212"));

        customers.sort(Comparator.comparing(Customer::getName));

        assertEquals("Arthur", customers.get(0).getName());
        assertEquals("Bob", customers.get(1).getName());
        assertEquals("John", customers.get(2).getName());
    }
}
