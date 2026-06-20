package com.example.example.com.example.lambda;

import java.util.Arrays;
import java.util.Optional;

public class OptionalExample {

    record Employee(String name, Address[] addresses) {}
    record Address(String street, String pincode) {}

    public static void main(String args[])
    {
        Address addr1 = new Address("MG Road", "560001");
        Address addr2 = new Address("Brigade Road", null);      // pincode null
        Address addr3 = new Address("Koramangala", "560034");

        // Create Employees with different address scenarios
        Employee emp = new Employee("Ankita", new Address[]{addr1, addr2});
        Employee emp2 = new Employee("John", null);              // address null
        Employee emp3 = new Employee("Rita", new Address[]{});   // empty address array
        Employee emp4 = new Employee("Alex", new Address[]{addr3});

        //access it with optional
        // Optional-based safe access to pincodes
        Optional.ofNullable(emp)
                .map(Employee::addresses)
                .filter(arr -> arr.length > 0)
                .ifPresent(addresses ->
                        Arrays.stream(addresses)
                                .filter(addr -> addr != null && addr.pincode() != null)
                                .map(Address::pincode)
                                .forEach(System.out::println)
                );

        
    }
}
