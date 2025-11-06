package Day23;

// --- Exercise106: Abstract Class and Subclass ---
abstract class Shape {
    abstract double area(); // abstract method

    void display() {
        System.out.println("Calculating area for shape...");
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

// --- Exercise107: Interface Vehicle ---
interface Vehicle {
    void start();
    void stop();
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("🚗 Car started.");
    }

    @Override
    public void stop() {
        System.out.println("🚗 Car stopped.");
    }
}

// --- Exercise108: Interface with Default and Static Method ---
interface Calculator {
    int add(int a, int b);

    default void showMessage() {
        System.out.println("🧮 Default Method: Performing calculation...");
    }

    static void version() {
        System.out.println("Calculator v1.0 (Static Method)");
    }
}

class SimpleCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }
}

// --- Exercise109: Multiple Interfaces ---
interface Walkable {
    void walk();
}

interface Speakable {
    void speak();
}

class Human implements Walkable, Speakable {
    @Override
    public void walk() {
        System.out.println("🚶 Human is walking...");
    }

    @Override
    public void speak() {
        System.out.println("🗣️ Human is speaking...");
    }
}

// --- Exercise110 (Bonus 🎯): Selenium-like WebActions Interface ---
interface WebActions {
    void openBrowser();
    void click(String element);
    void type(String element, String text);
    void closeBrowser();
}

class Chrome implements WebActions {
    @Override
    public void openBrowser() {
        System.out.println("🌐 Chrome browser opened.");
    }

    @Override
    public void click(String element) {
        System.out.println("Chrome clicked on: " + element);
    }

    @Override
    public void type(String element, String text) {
        System.out.println("Chrome typing '" + text + "' into: " + element);
    }

    @Override
    public void closeBrowser() {
        System.out.println("Chrome browser closed.");
    }
}

class Firefox implements WebActions {
    @Override
    public void openBrowser() {
        System.out.println("🔥 Firefox browser opened.");
    }

    @Override
    public void click(String element) {
        System.out.println("Firefox clicked on: " + element);
    }

    @Override
    public void type(String element, String text) {
        System.out.println("Firefox typing '" + text + "' into: " + element);
    }

    @Override
    public void closeBrowser() {
        System.out.println("Firefox browser closed.");
    }
}

// --- Main Driver Class ---
public class AbstractionAndInterfaceDemo {
    public static void main(String[] args) {

        System.out.println("=== Day 23 Practice Tasks ===\n");

        // Exercise106: Abstract Class
        System.out.println("1️⃣ Exercise106 – Abstract Class (Shape & Rectangle)");
        Rectangle rect = new Rectangle(10, 5);
        rect.display();
        System.out.println("Rectangle Area: " + rect.area());

        // Exercise107: Interface Vehicle
        System.out.println("\n2️⃣ Exercise107 – Interface Vehicle");
        Car car = new Car();
        car.start();
        car.stop();

        // Exercise108: Default & Static Methods
        System.out.println("\n3️⃣ Exercise108 – Interface Default & Static Methods");
        Calculator.version();
        SimpleCalculator calc = new SimpleCalculator();
        calc.showMessage();
        System.out.println("Addition Result: " + calc.add(15, 25));

        // Exercise109: Multiple Interfaces
        System.out.println("\n4️⃣ Exercise109 – Multiple Interfaces (Walkable & Speakable)");
        Human h = new Human();
        h.walk();
        h.speak();

        // Exercise110: WebActions Simulation
        System.out.println("\n5️⃣ Exercise110 – Selenium-like WebActions Simulation");

        WebActions chrome = new Chrome();
        chrome.openBrowser();
        chrome.click("Login Button");
        chrome.type("Username Field", "Suresh");
        chrome.closeBrowser();

        System.out.println();
        WebActions firefox = new Firefox();
        firefox.openBrowser();
        firefox.click("Search Box");
        firefox.type("Search Box", "Automation Testing");
        firefox.closeBrowser();
    }
}
