package Day4;

import java.util.Scanner;

public class ArrayExercises {
    public static void main(String[] args) {

        // --- 1. Array Print ---
        System.out.println("=== 1. Array Print ===");
        int[] arr1 = {5, 10, 15, 20, 25};

        System.out.println("Using for loop:");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println("\nUsing enhanced for loop:");
        for (int num : arr1) {
            System.out.print(num + " ");
        }

        // --- 2. Sum of Array ---
        System.out.println("\n\n=== 2. Sum of Array ===");
        int[] arr2 = {2, 4, 6, 8, 10};
        int sum = 0;
        for (int num : arr2) {
            sum += num;
        }
        System.out.println("Sum = " + sum);

        // --- 3. Find Maximum ---
        System.out.println("\n=== 3. Find Maximum ===");
        int[] arr3 = {12, 45, 7, 89, 32};
        int max = arr3[0];
        for (int num : arr3) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Maximum = " + max);

        // --- 4. Reverse Array ---
        System.out.println("\n=== 4. Reverse Array ===");
        int[] arr4 = {1, 2, 3, 4, 5};
        System.out.print("Reversed: ");
        for (int i = arr4.length - 1; i >= 0; i--) {
            System.out.print(arr4[i] + " ");
        }

        // --- 5. Bonus 🎯 Search in Array ---
        System.out.println("\n\n=== 5. Search in Array ===");
        int[] arr5 = {10, 20, 45, 30};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number to search: ");
        int search = sc.nextInt();

        boolean found = false;
        for (int num : arr5) {
            if (num == search) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found!");
        } else {
            System.out.println("Not Found!");
        }

        sc.close();
    }
}