package com.example.example.serialization;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String fullName; // renamed from "name"

    /*private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = ois.readFields();
        this.id = fields.get("id", 0);
        try {
            // even though "name" is not in this class, we can still try to read it
            String oldName = (String) fields.get("name", null);
            if (oldName != null) {
                this.fullName = oldName;
            } else {
                this.fullName = "Unknown";
            }
        } catch (Exception e) {
            this.fullName = "Unknown";
        }
    }
*/
    public String toString() {
        return "PersonV2{id=" + id + ", fullName='" + fullName + "'}";
    }

    public Person(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }
    // Custom backward compatibility logic
//    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
//        ObjectInputStream.GetField fields = ois.readFields();
//        this.id = fields.get("id", 0);
//
//        // Try to read old "name" field
//        try {
//            this.fullName = (String) fields.get("name", null);
//        } catch (IllegalArgumentException e) {
//            this.fullName = "Unknown";
//        }
//    }


}
