package com.example.example.com.example.lambda;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamQuestionsByMedium {

    public static void main(String args[]) {

        //Q. Find the longest string in a list of strings using Java streams:
        List<String> grp = Arrays.asList("ankita", "rajesh", "chinu", "ankitaaa");
        Optional<String> f = grp.stream()
                .max((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(f);

        List<String> str = grp.stream().distinct().toList();

        List<Integer> evenodd = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
//        evenodd.stream().filter(a->a%2==0).toList()
        Map<Boolean, List<Integer>> booleanStream = evenodd.stream().collect(Collectors.partitioningBy(a -> a % 2 == 0));
        System.out.println(booleanStream.get(true));
        System.out.println(booleanStream.get(false));
        //https://medium.com/@mehar.chand.cloud/java-stream-coding-interview-questions-part-1-dc39e3575727

        List<Employee> emp = Arrays.asList(new Employee("Ankita", 20)
                , new Employee("Rajesh", 30),
                new Employee("Chinu", 10));

        emp.stream().sorted((a, b) -> a.getName().compareTo(b.getName())).forEach(System.out::println);

        Collections.sort(emp, new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        System.out.println("Using Comapartor" + emp);
        Optional<Employee> sal = emp.stream().
                sorted((a, b) -> Integer.compare((int) a.getSalary(), (int) b.getSalary())).
                skip(1).findFirst();
        System.out.println(sal);

        String find = "Find minimum and maximums word length";
        String[] arr = find.split(" ");
        String min = arr[0], max = arr[0];

        for (String ar : arr) {
            if (ar.length() < min.length()) min = ar;
            if (ar.length() > max.length()) max = ar;
        }
        System.out.println(max + " And " + min);


//      List<Employee>

        int[] arr1 = {1, 1, 2, 2, 3, 4, 4, 5};

        //Arrays.stream(arr1).distinct().forEach(System.out::println);
        int arrIndex=1;
        for(int i=1;i<arr1.length;i++)
        {
                if(arr1[i]!=arr1[i-1])
                {
                    arr1[arrIndex]=arr1[i];
                    arrIndex++;
                }
        }
        for(int i=0;i<arrIndex;i++)
            System.out.println("Removind duplicates" +arr1[i]);

    List<Integer> l1=Arrays.asList(1,4,7,0,2);
    List<Integer> l2=Arrays.asList(9,10,3,6);
    List<List<Integer>> l3=List.of(l1,l2);

    List<Integer> l=l3.stream().flatMap(a->a.stream().sorted()).toList();
    System.out.println(l);

    }

}
