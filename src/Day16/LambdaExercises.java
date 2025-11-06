package Day16;

import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class LambdaExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 16 Practice Tasks ===\n");

        // --- Exercise71: Simple Lambda ---
        System.out.println("1️⃣ Exercise71 – Simple Lambda");
        Runnable greet = () -> System.out.println("Hello Automation!");
        greet.run();

        // --- Exercise72: Functional Interface + Lambda (Addition) ---
        System.out.println("\n2️⃣ Exercise72 – MathOperation (Addition)");
        MathOperation add = (a, b) -> a + b;
        int result = add.operate(10, 20);
        System.out.println("Addition Result: " + result);

        // --- Exercise73: Predicate<Integer> (Check Even) ---
        System.out.println("\n3️⃣ Exercise73 – Predicate<Integer>");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        int num = 15;
        System.out.println(num + " is even? " + isEven.test(num));
        System.out.println("10 is even? " + isEven.test(10));

        // --- Exercise74: Function<String,Integer> (String Length) ---
        System.out.println("\n4️⃣ Exercise74 – Function<String,Integer>");
        Function<String, Integer> strLength = s -> s.length();
        String word = "Automation";
        System.out.println("Length of \"" + word + "\" = " + strLength.apply(word));

        // --- Exercise75 (Bonus 🎯): Predicate + Consumer ---
        System.out.println("\n5️⃣ Exercise75 – Predicate + Consumer");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        Predicate<Integer> evenCheck = n -> n % 2 == 0;
        Consumer<Integer> printNum = n -> System.out.print(n + " ");

        System.out.print("Even Numbers: ");
        numbers.stream().filter(evenCheck).forEach(printNum);
        System.out.println();
    }
}
