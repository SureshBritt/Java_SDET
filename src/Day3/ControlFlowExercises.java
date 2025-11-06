package Day3;

import java.util.Scanner;

public class ControlFlowExercises {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- 1. Voting Eligibility (If-Else) ---
        System.out.println("=== 1. Voting Eligibility ===");
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }

        // --- 2. Day of the Week (Switch) ---
        System.out.println("\n=== 2. Day of the Week ===");
        System.out.print("Enter a number (1-7): ");
        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day number!");
        }

        // --- 3. Sum of Numbers (For Loop) ---
        System.out.println("\n=== 3. Sum of First 10 Natural Numbers ===");
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum);

        // --- 4. Factorial (While Loop) ---
        System.out.println("\n=== 4. Factorial Using While Loop ===");
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int factorial = 1, i = 1;
        while (i <= n) {
            factorial *= i;
            i++;
        }
        System.out.println("Factorial of " + n + " = " + factorial);

        // --- 5. Bonus 🎯 (Do-While Loop) ---
        System.out.println("\n=== 5. Number Guessing Game ===");
        int secret = 7;
        int guess;
        do {
            System.out.print("Guess the number (1–10): ");
            guess = sc.nextInt();
        } while (guess != secret);
        System.out.println("Correct!");

        sc.close();
    }
}