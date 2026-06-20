package com.example.example.com.example.lambda;

import jdk.jfr.DataAmount;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Data
public class Employee //implements Serializable

{
    String name;
    double salary;

    String department;

    public Employee(String name, double salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Double.compare(salary, employee.salary) == 0 && Objects.equals(name, employee.name) && Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, salary, department);
    }

    Employee(String name, double salary)
    {
        this.name=name;
        this.salary=salary;

    }


  /*  @Override
    public int compareTo(Employee o) {
        return (int) (this.salary-o.salary);
        //return 0;
    }*/
    @Override
    public String toString()
    {
        return this.name +" "+this.salary;
    }

    public static void main(String args[])
    {
        System.out.println("Hello");
        List<Employee> emp= new ArrayList<>(Arrays.asList(new Employee("Ankita",10),
                new Employee("Rajesh",20),new Employee("Chinu",10),new Employee("Binu",20)));

        emp.sort((e1,e2)->
        {
            if(e1.getSalary()!=e2.getSalary())
                return Double.compare(e1.getSalary(),e2.getSalary());
            else
                return e1.getName().compareTo(e2.getName());
        });

        emp.forEach(System.out::println);
    }

//    emp.stream()
//            .sorted(Comparator
//                            .comparingDouble(Employee::getSalary)
//       .thenComparing(Employee::getName))
//        .forEach(System.out::println);

}


