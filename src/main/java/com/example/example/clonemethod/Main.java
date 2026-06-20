package com.example.example.clonemethod;

class Address {
    String city;
    Address(String city) {
        this.city = city;
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();  // Shallow copy

//        Person p=new Person();
        //1.First, do a shallow copy
      //  Person cloned = (Person) super.clone();

        // Then, manually deep-copy the address
       // cloned.address = new Address(this.address.city);

        //2.
       // Address newAddress = new Address(this.address.city);
        //return new Person(this.name, newAddress);
    }
}

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address addr1 = new Address("New York");
        Person p1 = new Person("John", addr1);

        Person p2 = (Person) p1.clone();

        System.out.println(p1.address.city);  // Output: New York
        System.out.println(p2.address.city);  // Output: New York

        // Modify the address in the cloned object
        p2.address.city = "Los Angeles";
        p2.name="Ankita";

        // Since it's a shallow copy, changing p2's address affects p1's address as well
        System.out.println(p1.address.city);  // Output: Los Angeles
        System.out.println(p1.name);  // Output: Los Angeles


    }
}
