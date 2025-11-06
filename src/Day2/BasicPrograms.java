package Day2;

import java.util.Scanner;

public class BasicPrograms {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // --- 1. Simple Calculator ---
        System.out.println("=== Simple Calculator ===");
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.println("Sum: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
        System.out.println("Quotient: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // --- 2. Comparison Program ---
        System.out.println("\n=== Comparison Program ===");
        System.out.print("Enter first number (x): ");
        int x = sc.nextInt();
        System.out.print("Enter second number (y): ");
        int y = sc.nextInt();

        if (x > y) {
            System.out.println(x + " is greater than " + y);
        } else if (x < y) {
            System.out.println(x + " is smaller than " + y);
        } else {
            System.out.println(x + " is equal to " + y);
        }

        System.out.println("Is " + x + " even? " + (x % 2 == 0));
        System.out.println("Is " + y + " odd? " + (y % 2 != 0));

        // --- 3. Bonus Challenge 🎯 ---
        System.out.println("\n=== Bonus Challenge ===");
        int num = 7;
        System.out.println("Divisible by 2? " + (num % 2 == 0));
        System.out.println("Divisible by 3? " + (num % 3 == 0));
        System.out.println("Divisible by 5? " + (num % 5 == 0));

        sc.close();
    }
}