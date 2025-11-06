package Day9;

import java.io.*;
import java.util.Scanner;

// --- 5. Bonus 🎯 Custom Exception ---
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class ExceptionExercises {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // --- 1. Basic Exception Handling ---
        System.out.println("=== 1️⃣ Basic Exception Handling ===");
        try {
            System.out.print("Enter numerator: ");
            int num = sc.nextInt();
            System.out.print("Enter denominator: ");
            int den = sc.nextInt();
            int result = num / den;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }

        // --- 2. Array Exception Demo ---
        System.out.println("\n=== 2️⃣ Array Exception Demo ===");
        try {
            int[] arr = {10, 20, 30};
            System.out.println("Accessing index 5: " + arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }

        // --- 3. Multiple Catch + finally ---
        System.out.println("\n=== 3️⃣ Multiple Catch + finally ===");
        try {
            System.out.print("Enter number 1: ");
            int a = sc.nextInt();
            System.out.print("Enter number 2: ");
            int b = sc.nextInt();

            int div = a / b;
            System.out.println("Division = " + div);

            int[] nums = {1, 2, 3};
            System.out.println("Element at index 5: " + nums[5]);

        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("Execution Completed");
        }

        // --- 4. File Write and Read ---
        System.out.println("\n=== 4️⃣ File Write and Read ===");
        try {
            FileWriter writer = new FileWriter("Day9_notes.txt");
            writer.write("Learning Java Exception Handling and File I/O!");
            writer.close();
            System.out.println("✅ File written successfully!");

            BufferedReader reader = new BufferedReader(new FileReader("Day9_notes.txt"));
            String line;
            System.out.print("File content: ");
            while ((line = reader.readLine()) != null) {
                System.out.print(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }

        // --- 5. Bonus 🎯 Custom Exception ---
        System.out.println("\n\n=== 5️⃣ Custom Exception Demo ===");
        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            checkAge(age);
            System.out.println("Eligible to vote!");
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        sc.close();
    }

    // Custom checkAge() method
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above!");
        }
    }
}
