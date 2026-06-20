package com.example.example.com.example.lambda;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamByCognizant {

    record Employee(String name, Address[] addresses) {}
    record Address(String street, String pincode) {}

    public static void main(String args[]) {
        //xylem questionaddress null
        //address empty
        //pincode null
        // Create some Address instances
        Address addr1 = new Address("MG Road", "560001");
        Address addr2 = new Address("Brigade Road", null);      // pincode null
        Address addr3 = new Address("Koramangala", "560034");

        // Create Employees with different address scenarios
        Employee emp1 = new Employee("Ankita", new Address[]{addr1, addr2});
        Employee emp2 = new Employee("John", null);              // address null
        Employee emp3 = new Employee("Rita", new Address[]{});   // empty address array
        Employee emp4 = new Employee("Alex", new Address[]{addr3});

        // List of employees
        List<Employee> employees = List.of(emp1, emp2, emp3, emp4);
        // Extract pincodes safely, excluding nulls
              List<String> pin=  employees.stream().filter(e->e.addresses!=null).flatMap(a-> Arrays.stream(a.addresses)).
                        filter(a->a.pincode()!=null).map(Address::pincode).toList();
              System.out.println(pin);

        //count frequency of each charater and return maximum
        String name="Welcome to cognizant ankita vyas";

         name=name.replaceAll(" ","");

        Optional<Map.Entry<Character,Long>> result=name.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(
                 Function.identity(),Collectors.counting()
         )).entrySet().stream().max((e1,e2)-> Double.compare(e1.getValue(), e2.getValue()));

//        result.ifPresent(System.out.println(result.get().getKey() ));
        System.out.println(result);

        //Multiple list to single
        List<Integer> l1= Arrays.asList(1,2,3);
        List<Integer> l2= Arrays.asList(4,5,6);
        List<Integer> l3= Arrays.asList(7,8,9);

        List<List<Integer>> lst=List.of(l1,l2,l3);

        lst.stream().flatMap(a->a.stream()).forEach(System.out::println);

//        second most frequent from list
        List<String> names=List.of("An","An","An","ba","ba","ra");
       Optional<Map.Entry<String,Long>> ans= names.stream().
                collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
                entrySet().stream().sorted((e1,e2)->Double.compare(e2.getValue(),e1.getValue())).skip(1).findFirst();
    ans.ifPresent(System.out::println);


    //first non repeated character in strin
        String input="pprogramming";

        input.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(
                Function.identity(), LinkedHashMap::new,Collectors.counting()
                )).entrySet().stream().filter(e->e.getValue()==1).findFirst().ifPresent(k-> System.out.println("First non repeated character is: " + k.getKey()));

    //Remove duplicate from list

        List<Integer> l=List.of(1,2,3,4,5,1,2);

        l.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(a->a.getValue()==1).forEach((a)->System.out.println(a.getKey()));

        //list to map using stream

        List<String> words=List.of("Apple", "Banana");
        Map<String,Integer> m=words.stream().collect(Collectors.toMap(Function.identity(),String::length));
        System.out.println(m);

        //reverse string using stream

        String na="Ankita";

       String reverse= IntStream.range(0,na.length()).mapToObj(i->na.charAt(na.length()-i-1))
                 .map(String::valueOf) //.toString();
                .collect(Collectors.joining());
       System.out.println("reverse" +reverse);

       //By xylem
        // Define record types

    }
}