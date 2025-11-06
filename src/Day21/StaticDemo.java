package Day21;

public class StaticDemo {

    // --- Exercise96: Static variable counting objects ---
    static int objectCount = 0;

    public StaticDemo() {
        objectCount++;
    }

    // --- Exercise97: Static method for addition ---
    public static int add(int a, int b) {
        return a + b;
    }

    // --- Exercise98: Static block executes on class load ---
    static {
        System.out.println("📦 Static Block: StaticDemo class loaded into memory!");
    }

    public static void main(String[] args) {

        System.out.println("=== Day 21 Practice Tasks ===\n");

        // 96. Object count demo
        System.out.println("1️⃣ Exercise96 – Static variable tracking objects");
        StaticDemo obj1 = new StaticDemo();
        StaticDemo obj2 = new StaticDemo();
        StaticDemo obj3 = new StaticDemo();
        System.out.println("Objects created: " + StaticDemo.objectCount);

        // 97. Static method call without object
        System.out.println("\n2️⃣ Exercise97 – Static method for addition");
        int sum = StaticDemo.add(10, 20);
        System.out.println("Addition Result (10 + 20): " + sum);

        // 98. Static block message already printed at class load
        System.out.println("\n3️⃣ Exercise98 – Static block executes automatically (seen at program start)");

        // 99. Final constant (uncomment next line to see compile error)
        System.out.println("\n4️⃣ Exercise99 – Final constant immutability");
        final int MAX_USERS = 5;
        System.out.println("MAX_USERS = " + MAX_USERS);
        // MAX_USERS = 10; // ❌ Compile-time error: cannot assign a value to final variable

        // 100. Bonus – Framework Constants
        System.out.println("\n5️⃣ Exercise100 – FrameworkConstants class");
        System.out.println("Base URL: " + FrameworkConstants.BASE_URL);
        System.out.println("Timeout (sec): " + FrameworkConstants.TIMEOUT);
        System.out.println("Reports Path: " + FrameworkConstants.REPORTS_PATH);
    }
}
