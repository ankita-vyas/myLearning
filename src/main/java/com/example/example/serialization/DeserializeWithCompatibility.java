package com.example.example.serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializeWithCompatibility {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("person.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Person person = (Person) ois.readObject();

        ois.close();
        fis.close();

        System.out.println("Deserialized using modified class: " + person);
    }
}
