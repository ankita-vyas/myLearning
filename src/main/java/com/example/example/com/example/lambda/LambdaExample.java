package com.example.example.com.example.lambda;

import java.util.*;
import java.util.stream.Collectors;

public class LambdaExample {

    public static void main(String args[])
    {

        /*⚖️ Differences (VERY IMPORTANT)
        Method	      Mutable	  Add/Remove	Use case
        ArrayList	  ✅ Yes	   ✅ Yes	  General use
        Arrays.asList ⚠️ Partial	❌ No	  Fixed data
        List.of	      ❌ No	       ❌ No	  Read-only

        ist<String> list = Arrays.asList("A", "B");
        list.add("C"); // ❌ UnsupportedOperationException
        Stream	Depends	Depends	Processing*/

      /*  How to combine two lists
            ✅ 1. Using addAll() (simplest)
                List<Employee> result = new ArrayList<>(list1);
                result.addAll(list2);

            👉 ✔ Most used
            👉 ✔ Modifiable

             ✅ 2. Using Stream.concat()
                 List<Employee> result =
                Stream.concat(list1.stream(), list2.stream())
                        .collect(Collectors.toList());

            👉 ✔ Functional style
            👉 ✔ Good for pipelines

            ✅ 3. Using Stream.of()
                 List<Employee> result =
                Stream.of(list1, list2)
                        .flatMap(List::stream)
                        .collect(Collectors.toList())*/
        List<String> list=new ArrayList<>();  //List.of("Ankita","binu");  //

        list.add("Ankita");
        list.add("Rajesh");
        list.add("Ankita");
        list.add("Rajeshva");

        List<Integer> num= Arrays.asList(1,2,3,4,5);

        list.stream().collect(Collectors.groupingBy(s->s,Collectors.counting())).
                forEach((k,v)->System.out.println(k+ " "+v));
//        list.stream().sorted((e1,e2)->e1.length().compareTo(e2.length()))

        num.stream().map(n->n*n).forEach(System.out::println);

        List<String> newList = list.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        newList.forEach(System.out::println);

        char a='A';
        list.stream().filter(s->s.startsWith("A")).collect(Collectors.toList()).forEach(System.out::println);

        list.stream().distinct().sorted().forEach(System.out::println);

        //num.stream().filter(n->n%2==0 ? n+=n: Boolean.parseBoolean(" ")).forEach(System.out::println);

//        TreeSet<String> k=new TreeSet<>();
//        k.add(null);
//        k.add("ankita");

        System.out.println("Group Strings by their length");
        Map<Integer,Long> result=list.stream().
                collect(Collectors.groupingBy(String::length,Collectors.counting()));
        System.out.println(result);
//        result.size()

        System.out.println("Top N elemnts");
        List<Integer> numbers = Arrays.asList(1, 5, 9, 3, 6, 7, 2, 4);
        int N = 3;
        List<Integer> top=numbers.stream().sorted((e1,e2)->Double.compare(e1,e2))
                .sorted(Comparator.reverseOrder())
                .limit(N).toList();
        System.out.println(top);

        System.out.println("Flatten Lsit");
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8)
        );
        List<Integer> newInt=listOfLists.stream().
                    flatMap(e->e.stream()).toList();
        System.out.println("Flatten Lsit" +newInt);

        System.out.println("Remove Duplicates While Keeping Order");
        List<Integer> numb= Arrays.asList(1, 2, 3, 4, 2, 5, 3, 1);
        numb.stream().distinct().forEach(System.out::println);

        System.out.println("Count Occurrences of Each Character in a String");
        String input = "abcaabcc";
//        Map<Character,Integer> occ=input.chars().mapToObj()

      Map<Integer,Employee> m=new HashMap<>();
      m.put(1,new Employee("Ankita",200000));
        m.put(2,new Employee("Rajesh",2000));
        ArrayList<Double> lst=new ArrayList<>();
//        m.entrySet().stream();m.keySet().stream()
        m.values().stream().map(Employee::getSalary).sorted().forEach(System.out::println);

        for (Map.Entry<Integer, Employee> entry:m.entrySet())
        {
            Employee e=entry.getValue();
            lst.add(e.getSalary());
        }
            Collections.sort(lst);
        System.out.println(lst);





    }
}
