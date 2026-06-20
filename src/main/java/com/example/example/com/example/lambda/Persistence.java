package com.example.example.com.example.lambda;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Emp {
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Emp emp = (Emp) o;
        return id == emp.id && Double.compare(salary, emp.salary) == 0 && Objects.equals(name, emp.name) && Objects.equals(dept, emp.dept);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, dept, salary);
    }

    public void setId(int id) {
        this.id = id;
    }

    private String dept;
    private double salary;

    public Emp(int id, String name, String dept, double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public String getDept() {
        return dept;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString to print nicely
    @Override
    public String toString() {
        return "Emp{id=" + id + ", name='" + name + "', dept='" + dept + "', salary=" + salary + '}';
    }
}
class Dept
{
    String id;
    String deptname;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDeptname() {
        return deptname;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }
}
public class Persistence {

    public static void main(String args[]) {
        Integer s = null;
        System.out.println(s);
//        System.out.println(null);

        List<Emp> employees = Arrays.asList(
                new Emp(1, "Alice", "HR", 50000),
                new Emp(2, "Bob", "IT", 60000),
                new Emp(3, "Charlie", "HR", 55000),
                new Emp(4, "David", "IT", 65000),
                new Emp(5, "Eve", "Finance", 70000)
        );
//        List<String> list = Arrays.asList("a", "b", "c");
//        list.add("d");


        //employees.add(new Emp(6,null,null,900));

        // Grouping employees by department
        Map<String, List<Emp>> empByDept = employees.stream()
                .collect(Collectors.groupingBy(Emp::getDept));

        // Print the result
        empByDept.forEach((dept, empList) -> {
            System.out.println("Department: " + dept);
            empList.forEach(System.out::println);
            System.out.println(); // newline for separation

        });


        Map<Dept, List<Emp>> m = new HashMap();

        // Create Dept objects
        Dept hr = new Dept();
        hr.setId("D1");
        hr.setDeptname("HR");

        Dept it = new Dept();
        it.setId("D2");
        it.setDeptname("IT");

        // Create Employee lists
        List<Emp> hrEmployees = new ArrayList<>();
        hrEmployees.add(new Emp(1, "Alice", "HR", 50000));
        hrEmployees.add(new Emp(2, "Bob", "HR", 52000));

        List<Emp> itEmployees = new ArrayList<>();
        itEmployees.add(new Emp(3, "Charlie", "IT", 60000));
        itEmployees.add(new Emp(4, "David", "IT", 65000));

        // Put data into the map
        m.put(hr, hrEmployees);
        m.put(it, itEmployees);

        // Print the map
        m.forEach((dept, employee) -> {
            System.out.println("Department: " + dept.getDeptname());
            employee.forEach(emp -> System.out.println("  " + emp));
        });

        //m.entrySet().stream().map(e->e.getValue().stream().filter(e->e));
//        Map<Dept, List<Emp>> filteredMap = m.entrySet().stream()
//                .map(entry -> entry.getValue().stream()
//                        .filter(emp -> emp.getSalary() > 10000) // Filter based on salary
//                        .collect(Collectors.toList()) // Collect the filtered employees back into a list
//                ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

//                forEach(filteredList -> {
//                    // Optionally: Print or do something with the filtered list
//                    filteredList.forEach(System.out::println);
//                });
        Map<Dept, List<Emp>> filteredMap2 = m.entrySet()
                .stream()
                .map(entry -> new AbstractMap.SimpleEntry<>(
                        entry.getKey(), // the key (Dept object)
                        entry.getValue().stream() // the filtered value (List<Emp> after filtering)
                                .filter(emp -> emp.getSalary() > 10000)
                                .collect(Collectors.toList()) // Collect filtered employees back into a list
                ))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        //Add 2 list to 1
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(4, 5, 6);

        List<Integer> l3 = Stream.concat(list1.stream(), list2.stream())
                .collect(Collectors.toList());
        System.out.println(l3); // [1, 2, 3, 4, 5, 6]

        List<Integer> l8 = new ArrayList<>(list1);
        l3.addAll(list2);

        Stream.of(true, false)
                .map(String::valueOf)
                .map(String::toUpperCase)
                .forEach(System.out::println);

    }
}
