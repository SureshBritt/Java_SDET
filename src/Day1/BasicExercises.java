package Day1;

public class BasicExercises {
    public static void main(String[] args) {
        // --- Part 1: Declare and print name, age, and Java liking ---
        String name = "Suresh";
        int age = 30;
        boolean likesJava = true;
        System.out.println("My name is " + name + ", I am " + age + " years old, and it is " + likesJava + " that I like Java.");

        // --- Part 2: Store two integers and print sum, difference, product, quotient ---
        int num1 = 20;
        int num2 = 5;
        System.out.println("\nSum: " + (num1 + num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Quotient: " + (num1 / num2));

        // --- Bonus: Compare two integers ---
        int a = 15;
        int b = 10;
        if (a > b) {
            System.out.println("\n" + a + " is greater than " + b);
        } else if (a < b) {
            System.out.println("\n" + a + " is less than " + b);
        } else {
            System.out.println("\n" + a + " is equal to " + b);
        }
    }
}