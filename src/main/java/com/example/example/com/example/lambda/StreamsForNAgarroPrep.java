package com.example.example.com.example.lambda;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Data
public class StreamsForNAgarroPrep {


    public static void main(String args[]) {
        List<Integer> num = Arrays.asList(1, 5, 5, 2, 6, 7, 2, 4,-1);

        //list out the duplicates
//        num.stream().

        //1.Remove uplicate
        num.stream().distinct().forEach(System.out::println);

        //2.find max and min
//       Integer max= num.stream().max(Double::compare).get();
        Optional<Integer> max = num.stream().max(Integer::compare);

        //3.sumof even num
        int sum = num.stream().filter(a -> a % 2 == 0).mapToInt(i -> i).sum();
        System.out.println("3. Sum of even no is " + sum);

        //conver list of string to uppercase
        List<String> str2 = Arrays.asList("ankita", "rajesh");
        str2.stream().map(String::toUpperCase).forEach(System.out::println);

        //group element by length of string --{chinu=1, rajesh=1, ankita=2}
        List<String> grp = Arrays.asList("ankita", "rajesh", "chinu", "ankita");
        Map<String, Long> m = grp.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(m);

        //group element by length of string --{5=[chinu], 6=[ankita, rajesh, ankita]}
        List<String> grp2 = Arrays.asList("ankita", "rajesh", "chinu", "ankita");
        Map<Integer, List<String>> m2 = grp.stream().
                collect(Collectors.groupingBy(a -> a.length(), Collectors.toList()));
        System.out.println(m2);
        List<String> grp4 = Arrays.asList("ankita", "rajesh", "chinu", "ankita");
        Map<Integer, List<String>> groupedByLength = grp4.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("groupedByLength"+groupedByLength);

        //Flatten list
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8)
        );
        List<Integer> newList = listOfLists.stream().flatMap(a -> a.stream()).collect(Collectors.toList());
        System.out.println(newList);


        //Find the First Non-Repeating Character in a String Using Streams
        String str = "abcab";
        // Step 1: Count character frequencies using LinkedHashMap to maintain order
        Map<Character, Long> frequencyMap = str.chars()
                .mapToObj(c -> (char) c)  // Convert IntStream to Stream<Character>
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,      // Preserve insertion order
                        Collectors.counting()    // Count occurrences
                ));
        Optional<Character> firstNonRepeating = frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();

        // Output result
        System.out.println("First non-repeating character: " + firstNonRepeating.orElse(null));

        //second larget number         List<Integer> num = Arrays.asList(1, 5, 5, 2, 6, 7, 2, 4);
        Optional<Integer> x=num.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(x.orElse(null));

        //check if all elements are psoitive
        boolean result=num.stream().allMatch(a-> a>=0);
        System.out.println(result);

        //longest string         List<String> grp2 = Arrays.asList("aaaankita", "rajesh", "chinu", "ankita");
        List<String> grp3 = Arrays.asList("aaaankita", "rajesh", "chinu", "ankita");
        Optional<String> in=grp3.stream().max(Comparator.comparing(String::length));
        System.out.println(in);
//
//        13. Find the Average of All Numbers in a List Using Streams
//        Problem: Given a list of integers, find the average of the numbers using streams.
//        List<Integer> num = Arrays.asList(1, 5, 5, 2, 6, 7, 2, 4,-1);
//                Example Input: [1, 2, 3, 4, 5]
//
//        Example Output: 3.0
//
//        Hints: Use average().
        OptionalDouble d=num.stream().mapToInt(a->a).average();
        System.out.println(d);
//
//        14. Create a List of Squares of Numbers from 1 to N Using Streams
//        Problem: Given a number N, create a list of squares of integers from 1 to N using streams.
//
//        Example Input: 5
//
//        Example Output: [1, 4, 9, 16, 25]
//
//        Hints: Use IntStream.rangeClosed() and map().
//
        int N=5;
        List<Integer> squares = IntStream.rangeClosed(1, N)
                .map(n -> n * n)
                .boxed()
                .toList();

        System.out.println("Squares from 1 to " + N + ": " + squares);


//        15. Convert a List of Integers to a Set of Strings Representing the Numbers
//        Problem: Given a list of integers, convert the list into a set of strings where each string represents the number.
//
//                Example Input: [1, 2, 3, 4, 5]
//
//        Example Output: ["1", "2", "3", "4", "5"]
//
//        Hints: Use map() and Collectors.toSet().
//
        List<Integer> numbers = List.of(3, 2, 3, 2, 4, 5, 3);
        Set<String> stringSet = numbers.stream()
                .map(String::valueOf) // or .map(n -> n.toString())
                .collect(Collectors.toSet());

        System.out.println("Set of Strings: " + stringSet);
//        16. Find the First Element in a List that is Divisible by 3
//        Problem: Given a list of integers, find the first element divisible by 3.
//
        Optional<?> v=numbers.stream().filter(a-> a%3==0).findFirst();
        System.out.println("Set of Strings: " + v);

//        Example Input: [1, 5, 6, 7, 9]
//
//        Example Output: 6
//
//        Hints: Use filter() and findFirst().
//
//        17. Sum the Length of All Strings in a List Using Streams
//        Problem: Given a list of strings, sum up the lengths of all the strings.
//
        int sum2=grp3.stream().map(String::length).mapToInt(a->a).sum();
        System.out.println("Alll    sum : " + sum2);

//                Example Input: ["apple", "banana", "cherry"]
//
//        Example Output: 16 (5 + 6 + 5)
//
//        Hints: Use mapToInt() and sum().
//
//        18. Check if Any String in a List Contains the Substring "abc"
//        Problem: Given a list of strings, check if any string contains the substring "abc".
//
//                Example Input: ["apple", "banana", "cherry", "abca"]
//
//        Example Output: true
//
//        Hints: Use anyMatch().
        List<String> strings = List.of("hello", "abcde", "test", "123abc456", "nope");

        boolean containsABC = strings.stream()
                .anyMatch(s -> s.contains("abc"));

        System.out.println("Any string contains 'abc': " + containsABC);
//
//        19. Find the Most Frequent Element in a List Using Streams
//        Problem: Given a list of integers, find the most frequent element.
//        List<Integer> numbers = List.of(3, 2, 3, 2, 4, 5, 3);
        int fre=numbers.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
                entrySet().stream().
                max((a,b)->a.getValue().compareTo(b.getValue())).map(Map.Entry::getKey).get();
        System.out.println("Any string contains 'abc': " + fre);

//        Example Input: [1, 2, 3, 2, 1, 2]
//
//        Example Output: 2
//
//        Hints: Use groupingBy() and maxBy().
//
//        20. Generate a List of Fibonacci Numbers Up to N Using Streams
//        Problem: Generate a list of Fibonacci numbers uffp to N using Streams.
//
//                Example Input: 10
//
//        Example Output: [0, 1, 1, 2, 3, 5, 8]
//
//        Hints: Use Stream.iterate().
        int K = 100;

        List<Integer> fibonacci = Stream.iterate(new int[]{0, 1},
                        a -> new int[]{a[1], a[0] + a[1]})
                .map(a -> a[0])
                .takeWhile(n -> n <= K)  // Java 9+
                .collect(Collectors.toList());

        System.out.println("Fibonacci numbers up to " + K + ": " + fibonacci);


    }
}