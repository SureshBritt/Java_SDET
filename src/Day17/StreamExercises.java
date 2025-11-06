package Day17;

import java.util.*;
import java.util.stream.*;

public class StreamExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 17 Practice Tasks ===\n");

        // --- Exercise76: filter() – Print even numbers ---
        System.out.println("1️⃣ Exercise76 – filter() for even numbers");
        List<Integer> nums = Arrays.asList(3, 8, 12, 5, 9, 10, 12, 8);
        System.out.print("Even Numbers: ");
        nums.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // --- Exercise77: map() – Convert names to uppercase ---
        System.out.println("\n2️⃣ Exercise77 – map() to uppercase names");
        List<String> names = Arrays.asList("Suresh", "Anita", "Maya", "John");
        System.out.println("Original: " + names);
        List<String> upperNames = names.stream()
                                       .map(String::toUpperCase)
                                       .collect(Collectors.toList());
        System.out.println("Uppercase: " + upperNames);

        // --- Exercise78: sorted() and distinct() – Unique cities sorted ---
        System.out.println("\n3️⃣ Exercise78 – sorted() + distinct()");
        List<String> cities = Arrays.asList("Dallas", "Chicago", "Austin", "Dallas", "Houston", "Chicago");
        System.out.println("Original: " + cities);
        List<String> uniqueSorted = cities.stream()
                                          .distinct()
                                          .sorted()
                                          .collect(Collectors.toList());
        System.out.println("Unique & Sorted: " + uniqueSorted);

        // --- Exercise79: reduce() – Calculate sum ---
        System.out.println("\n4️⃣ Exercise79 – reduce() for sum");
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);
        int sum = numbers.stream()
                         .reduce(0, (a, b) -> a + b);
        System.out.println("Sum of numbers = " + sum);

        // --- Exercise80 (Bonus 🎯): Method Reference ---
        System.out.println("\n5️⃣ Exercise80 – Method Reference");
        System.out.println("Printing numbers using method reference:");
        numbers.forEach(System.out::println); // replaces lambda n -> System.out.println(n)
    }
}
