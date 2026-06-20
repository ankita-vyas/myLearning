package com.example.example.com.example.lambda;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ArrayCount {


    public static void main(String args[])
    {

     List<Employee> emp=Arrays.asList(new Employee("Ankita",50)
     ,new Employee("Rajesh",50),
             new Employee("Rajesh pareek",30),
             new Employee("Chinu",10));

     //Total Salary
      Double sumOfSal= emp.stream().mapToDouble(Employee::getSalary).sum();
      System.out.println("sumOfSal "+sumOfSal);

      //group emp by their salary
       Map<Double, List<Employee>> groupedBySal = emp.stream()
               .collect(Collectors.groupingBy(Employee::getSalary));

       System.out.println("groupedBySal "+groupedBySal);

       //Find names having n in string
        List<String> words=Arrays.asList("Apple","Cat","Banana");
        words.stream().filter(e->e.contains("n")).forEach(System.out::println);


      //Give gretaest salary below gives only salary not compelte obhect
//        double maxSalary = emp.stream()
//                .mapToDouble(Employee::getSalary)
//                .max()
//                .getAsDouble();

      /*  you only told max works on primitive type

        Yes — but that refers to the primitive stream version of max:

        IntStream.max()

        LongStream.max()

        DoubleStream.max()

        These are available only when using mapToInt, mapToLong, mapToDouble.

            But Stream<T> also has max():

<T> Optional<T> max(Comparator<? super T> comparator)


        This version works on ANY object — but needs a Comparator.

✔ Summary
        Requirement	Correct method	Result
        Get the Employee with max salary	emp.stream().max(comparator)	Optional<Employee>
        Get only the max salary value	emp.stream().mapToDouble(...).max()	double*/
        System.out.println("1.Give gretaest salary");
     Optional<Employee> w1= emp.stream().max((e1, e2)->Double.compare(e1.getSalary(),e2.getSalary()));
     System.out.println("Result Of sorting "+w1);

     Optional<Employee> w= emp.stream().reduce((a, b)->a.getSalary()>b.getSalary() ?a:b);
//       Employee oldestEmployee = emp.stream()
//               .max(Comparator.comparingDouble(Employee::getSalary))
//               .orElseThrow(() -> new NoSuchElementException("No employee found"));

     //  System.out.println(oldestEmployee.getName());
       System.out.println("Result Of sorting "+w);

        System.out.println("2.Sort employess based on salary");
        List<Employee> e4=emp.stream().sorted((e1,e2)->Double.compare(e1.getSalary(),e2.getSalary())).toList();
        System.out.println("Result Of sorting "+e4);

        System.out.println("3.give emp s>10");
        emp.stream().filter(e->e.salary>10).forEach(System.out::println);

        System.out.println("4.Get Average");
        OptionalDouble sum= emp.stream().mapToDouble(Employee::getSalary).average();
        System.out.println("Get Average"+sum);

        List<Employee> emp2=Arrays.asList(new Employee("Ankita",20)
                ,new Employee("Rajesh",30),
                new Employee("Chinu",10));
       //max salary another way
        Optional<Employee> sal=emp2.stream().max(Comparator.comparingDouble(Employee::getSalary));
        System.out.println(sal.get().getSalary());

        //List of names of emp
        emp2.stream().map(e->e.getName()).forEach(System.out::println);
       /*List<Employee> em=*/ emp2.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(System.out::println);//toList();
        System.out.println("5.Group emp by salary range");

        List<Employee> emp3=Arrays.asList(new Employee("Ankita",20,"IT")
                ,new Employee("Rajesh",50,"IT"),
                new Employee("Rajesh pareek",30,"Admin"),
                new Employee("Chinu",30,"Sales"));

     Map<Double, List<Employee>> collect =
             emp3.stream().collect(Collectors.groupingBy(Employee::getSalary));
     System.out.println("5" +collect);

    //Find highest salary in each department Collectors.maxBy() --compare inside map values....Collectors.mapping() --transform values,,toMap-create map

      /*  Map<String, Optional<Employee>> result =
                emp.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDept,
                                Collectors.maxBy(Comparator.comparingInt(Employee::getSal))
                        ));*/
    Map<String,Optional<Employee>> m= emp3.stream().collect(Collectors.groupingBy(Employee::getDepartment)).entrySet()
             .stream().collect(Collectors.toMap(Map.Entry::getKey, e->e.getValue().stream().max((e1, e2)->Double.compare(e1.getSalary(),e2.getSalary()))));
    System.out.println("highest salary in each department "+m);


    //Give first non repeating character
     String name="Ankita Vyas";
     Character result1 = name.replaceAll(" ", "").toLowerCase()
             .chars()
             .mapToObj(c -> (char) c)
             .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
             .entrySet()
             .stream()
             .filter(e -> e.getValue() == 1)
             .map(Map.Entry::getKey)
             .findFirst()
             .orElse(null);

     System.out.println("First non-repeating character: " + result1);

     //remove duplicates characters from string
     String rem=name.replaceAll(" ","").chars().mapToObj(c -> String.valueOf((char) c))
             .map(String::toLowerCase).distinct().collect(Collectors.joining());
   System.out.println("remove duplicates from string" +rem);

   //Prints character and its count
   name.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).
           forEach((a,b)->System.out.println(a +" "+b));

   //Reverse string
     String reversed = IntStream.rangeClosed(1, name.length())
             .mapToObj(i -> String.valueOf(name.charAt(name.length() - i)))
             .collect(Collectors.joining());
     System.out.println(reversed);
//.map() → still returns IntStream
//        joining() needs Stream<String>, not IntStream


        //Revrse each word
     String sentence = "Hello Java Streams";

     String result = Arrays.stream(sentence.split(" "))  // Split into words
             .map(word ->
                     IntStream.rangeClosed(1, word.length()) // For each word, reverse it
                             .mapToObj(i -> String.valueOf(word.charAt(word.length() - i)))
                             .collect(Collectors.joining())
             )
             .collect(Collectors.joining(" "));  // Join the reversed words with space

     System.out.println(result);

   //  sort string by frequency
//     return s.chars()  // IntStream of Unicode values
//             .mapToObj(c -> (char) c)  // convert to Character
//             .collect(Collectors.groupingBy(
//                     Function.identity(),
//                     Collectors.counting()  // count frequency
//             ))
//             .entrySet()
//             .stream()
//             .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))  // descending frequency
//             .map(e -> String.valueOf(e.getKey()).repeat(e.getValue().intValue()))  // repeat char
//             .collect(Collectors.joining());  // join into string

    }
}
