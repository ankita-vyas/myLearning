package com.example.example.clonemethod;

public class PersonByCloneMethod implements Cloneable {

    String name="Rajesh";
    int age=30;

    PersonByCloneMethod(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

    PersonByCloneMethod()
    {
        super();
    }
    @Override
    public PersonByCloneMethod clone() {
        try {
            PersonByCloneMethod clone = (PersonByCloneMethod) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
//@Override
//public Object clone() {
//    try {
////        PersonByCloneMethod clone = (PersonByCloneMethod) super.clone();
//        // TODO: copy mutable state here, so the clone can't change the internals of the original
//        return super.clone();
//    } catch (CloneNotSupportedException e) {
//        throw new AssertionError();
//    }
//    }

    public static void main(String args[])
    {

        PersonByCloneMethod p1=new PersonByCloneMethod();
//        PersonByCloneMethod p2=p1.clone();

        PersonByCloneMethod p2= (PersonByCloneMethod) p1.clone();
        p1.age=50;
        p2.name="Ankita";
        System.out.println("Person p1" + p1.name +" " +p1.age);
        System.out.println("Person p1" + p2.name +" " +p2.age);

    }
}

