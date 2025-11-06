package Day6;

// --- 1. Class and Object ---
class Car {
    String brand;
    int year;

    void displayInfo() {
        System.out.println("Car Brand: " + brand + ", Year: " + year);
    }
}

// --- 2 & 3. Parameterized Constructor + Static Variable Demo ---
class Person {
    String name;
    int age;
    static int count = 0; // static variable shared by all objects

    // 5. Using 'this' keyword in constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    void showPerson() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// --- 4. Encapsulation Example ---
class BankAccount {
    private double balance; // private field (encapsulated)

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

// --- Main Class ---
public class OOPExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 6 Practice Tasks ===\n");

        // 1. Class and Object
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.year = 2020;

        Car car2 = new Car();
        car2.brand = "Tesla";
        car2.year = 2023;

        car1.displayInfo();
        car2.displayInfo();

        // 2 & 3. Parameterized Constructor and Static variable
        System.out.println("\n=== Person Class Demo ===");
        Person p1 = new Person("Suresh", 30);
        Person p2 = new Person("Anita", 28);
        p1.showPerson();
        p2.showPerson();
        System.out.println("Total persons created: " + Person.count);

        // 4. Encapsulation Example
        System.out.println("\n=== BankAccount Encapsulation Demo ===");
        BankAccount acc = new BankAccount(1000);
        acc.deposit(500);
        acc.withdraw(300);
        acc.withdraw(1500); // invalid
        System.out.println("Final Balance: $" + acc.getBalance());
    }
}
