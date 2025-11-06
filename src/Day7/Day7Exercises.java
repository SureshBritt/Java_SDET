package Day7;

// --- 1 & 2. Simple Inheritance + super keyword ---
class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) { // parent constructor
        this.name = name;
        this.salary = salary;
    }

    public void printPay() {
        System.out.println("Employee: " + name + ", Base Salary: " + salary);
    }
}

class Manager extends Employee {
    private double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary);              // 2. call parent constructor
        this.bonus = bonus;               // bonus specific to Manager
    }

    public double totalPay() {
        return salary + bonus;
    }

    @Override
    public void printPay() {
        System.out.println("Manager: " + name +
                ", Base: " + salary +
                ", Bonus: " + bonus +
                ", Total: " + totalPay());
    }
}

// --- 3. Method Overriding (Shapes) ---
abstract class Shape {
    public abstract double area();
}

class Circle extends Shape {
    private final double r;
    public Circle(double r) { this.r = r; }
    @Override public double area() { return Math.PI * r * r; }
}

class Rectangle extends Shape {
    private final double w, h;
    public Rectangle(double w, double h) { this.w = w; this.h = h; }
    @Override public double area() { return w * h; }
}

// --- 5. Bonus: Constructor Chaining (super() + this()) ---
class Base {
    public Base() {
        System.out.println("Base() no-arg");
    }
    public Base(String msg) {
        System.out.println("Base(String) -> " + msg);
    }
}

class Derived extends Base {
    public Derived() {
        this("from no-arg");     // calls Derived(String) first
        System.out.println("Derived() no-arg");
    }
    public Derived(String info) {
        super("called by Derived"); // then calls Base(String)
        System.out.println("Derived(String) -> " + info);
    }
}

// --- Driver/Main ---
public class Day7Exercises {
    public static void main(String[] args) {

        System.out.println("=== 1 & 2. Inheritance + super ===");
        Employee e = new Employee("Alice", 60000);
        Manager m = new Manager("Suresh", 80000, 15000);
        e.printPay();
        m.printPay();

        System.out.println("\n=== 3 & 4. Overriding + Polymorphism ===");
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Circle(1.5),
            new Rectangle(2.5, 6)
        };

        // 4. Polymorphism: dynamic binding of area()
        for (Shape s : shapes) {
            System.out.printf("%s area = %.2f%n",
                    s.getClass().getSimpleName(), s.area());
        }

        System.out.println("\n=== 5. Bonus: Constructor Chaining ===");
        new Derived();            // triggers this() -> super() chain
        System.out.println("---");
        new Derived("custom call");
    }
}
