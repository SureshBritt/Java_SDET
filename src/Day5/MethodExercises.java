package Day5;

public class MethodExercises {

    // 1. Simple Greeting Method
    public static void greetUser() {
        System.out.println("Welcome, Suresh!");
    }

    // 2. Addition Method
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // 3. Find Even/Odd
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // 4. Method Overloading
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // 5. Bonus 🎯 – Factorial Method
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // --- main method ---
    public static void main(String[] args) {
        System.out.println("=== Day 5 Practice Tasks ===\n");

        // 1. Greeting
        greetUser();

        // 2. Addition
        int sum = addNumbers(10, 20);
        System.out.println("Sum = " + sum);

        // 3. Even/Odd check
        System.out.println("Is 4 even? " + isEven(4));
        System.out.println("Is 9 even? " + isEven(9));

        // 4. Method Overloading
        System.out.println("Multiply(3, 5) = " + multiply(3, 5));
        System.out.println("Multiply(2, 4, 6) = " + multiply(2, 4, 6));

        // 5. Factorial
        System.out.println("Factorial of 5 = " + factorial(5));
    }
}
