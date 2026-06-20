package com.example.example.serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializePerson {
    public static void main(String[] args) throws IOException {
        Person person = new Person(101, "Ankita");

        FileOutputStream fos = new FileOutputStream("person.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(person);

        oos.close();
        fos.close();

        System.out.println("Person object serialized to person.ser");
    }
}
/*
Person person = new Person(101, "Ankita");

PrintWriter pw = new PrintWriter(new FileWriter("person.txt"));

        pw.println(person.getId());
        pw.println(person.getName());

        pw.close();

        System.out.println("Person data written to person.txt");
import java.io.BufferedReader;
import java.io.FileReader;

public class PersonFromText {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("person.txt"));

        int id = Integer.parseInt(br.readLine());
        String name = br.readLine();

        Person person = new Person(id, name);

        System.out.println("ID = " + person.getId());
        System.out.println("Name = " + person.getName());

        br.close();
    }
}
*/
