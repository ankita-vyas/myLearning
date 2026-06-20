package com.example.example.com.example.lambda;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Wissen {
    public static void main(String args[])
    {
        // Create Employee lists
        List<Emp> emp = new ArrayList<>();
        emp.add(new Emp(1, "Alice", "HR", 50000));
        emp.add(new Emp(2, "Bob", "HR", 5200));
        emp.add(new Emp(4, "Charlie", "IT", 60000));
        emp.add(new Emp(4, "Alice", "IT", 40000));


        //sort emp by name and sal--its hiding the first sort
        List<Emp> sortList=emp.stream().sorted(Comparator.comparing(Emp::getName))
                .sorted(Comparator.comparing(Emp::getSalary)).toList();

        //Big Logic
        List<Emp> sortList1=emp.stream().sorted((e1,e2)->{
            int nameCompare=e1.getName().compareTo(e2.getName());
            if(nameCompare!=0) return nameCompare;
            else return Double.compare(e1.getSalary(), e2.getSalary());
        }).toList();
        System.out.println("Long method" +sortList1);

            //Sort by name and salary like if name is equal then sort bby salary
        List<Emp> sortLis=emp.stream().sorted(Comparator.comparing(Emp::getName).thenComparing(Emp::getSalary))
               .toList();
        System.out.println("Short method" +sortLis);
        List<Emp> sort=emp.stream().sorted(
                        (e1,e2)->{
                            int namcomp=e1.getName().compareTo(e2.getName());
                            return namcomp!=0 ?namcomp:Double.compare(e1.getSalary(), e2.getSalary());
                        }
                )
                .toList();
        System.out.println(sort);
        System.out.println(sort.equals(sortLis));

        //Remove duplicate if they have same id
//        3. toMap(keyMapper, valueMapper, mergeFunction, mapSupplier)
     List<Emp> removeDupl= new ArrayList<>(emp.stream().collect(Collectors.toMap(
                Emp::getId,  // Key mapper: how to generate keys (here, employee ID)
                e -> e,           // Value mapper: the actual object to store in the map (the Employee itself)
                (e1, e2) -> e1    // Merge function: what to do if duplicate keys are found (keep the first one)
        )).values());
        System.out.println(removeDupl);

        //Remove duplicate if they have same id
        List<Emp> removeDupl2= new ArrayList<>(emp.stream().collect(Collectors.toMap(
                Emp::getId,  // Key mapper: how to generate keys (here, employee ID)
                e -> e,           // Value mapper: the actual object to store in the map (the Employee itself)
                (e1, e2) -> e2    // Merge function: what to do if duplicate keys are found (keep the first one)
        )).values());
        System.out.println(removeDupl2);
        System.out.println("Result" + removeDupl.equals(removeDupl2));
//        Map<K, V> map = new HashMap<>();
//        for (Employee e : employees) {
//            K key = e.getId(); // this is the key mapper
//            V value = e;       // this is the value mapper
//
//            if (!map.containsKey(key)) {
//                map.put(key, value);
//            } else {
//                // Duplicate key found: resolve using merge function
//                map.put(key, mergeFunction.apply(map.get(key), value));
//            }

        //First non repetitive character in String

        String str="Ankita";
        Optional<Character> nonRepeat=str.chars().mapToObj(a -> (char) a).map(Character::toLowerCase).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1).findFirst().map(Map.Entry::getKey);

        System.out.println("First non repeating character"+nonRepeat);

        //✅ Input commulative sum
        //Short answer: Streams don’t allow modifying a normal local variable, but AtomicInteger works because it is mutable.
        //[1, 2, 3, 4, 5, 6]
        //📌 Simple explanation
        //What you try to change	Allowed in lambda?	Why
        //int sum = 0; sum++;	❌ Not allowed	Local variable must be final/effectively final
        //AtomicInteger sum; sum.incrementAndGet();	✅ Allowed	Reference is final, internal value can change
        //✅ Output
        //A final variable cannot be reassigned
        //
        //Doing sum = sum + n is reassignment
        //
        //Lambdas cannot modify captured variables
        //[1, 3, 6, 10, 15, 21]
        List<Integer> lst=Arrays.asList(1, 2, 3, 4, 5, 6);
        AtomicInteger at=new AtomicInteger(0);
        List<Integer> list = lst.stream().map(n->at.addAndGet(n)).toList();
        System.out.println(list);


        //Find max fre element and if same fre element appers twice then print largest one

        int arr[]={1,1,1,2,3,4,2,0,2,2,3,3,3};

       Map<Integer,Integer> map=new HashMap<>();
       int l=0;
       for(int num:arr)
       {
           map.put(num,map.getOrDefault(num,0)+1);
           if(map.get(num)>l)
               l=map.get(num);

       }
        System.out.println("l"+l);
        int bestNum = -1;
        int bestFreq = -1;
       for(Map.Entry<Integer,Integer> m:map.entrySet())
       {
           if(m.getValue()==l && m.getKey()>bestNum)
           {
               bestNum=m.getKey();
           }
       }
        System.out.println(bestNum);
    }
}
