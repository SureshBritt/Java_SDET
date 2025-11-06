package Day22;

public class InnerClassExamples {

    private String outerMessage = "Hello from Outer Class!";

    // --- Exercise101: Non-static Inner Class ---
    class Inner {
        void display() {
            System.out.println("1️⃣ Exercise101 – Non-static Inner Class");
            System.out.println("Message from Outer: " + outerMessage);
        }
    }

    // --- Exercise102: Static Nested Class ---
    static class Config {
        static final String BASE_URL = "https://qa.environment.com";
        static final int TIMEOUT = 30;

        static void printConfig() {
            System.out.println("\n2️⃣ Exercise102 – Static Nested Class");
            System.out.println("Base URL: " + BASE_URL);
            System.out.println("Timeout: " + TIMEOUT + " seconds");
        }
    }

    // --- Exercise103: Local Inner Class inside a method ---
    void validateData(String data) {
        System.out.println("\n3️⃣ Exercise103 – Local Inner Class inside a Method");
        class Validator {
            boolean isValid(String input) {
                return input != null && !input.isBlank() && input.length() > 3;
            }
        }

        Validator validator = new Validator();
        if (validator.isValid(data))
            System.out.println("✅ Data \"" + data + "\" is valid.");
        else
            System.out.println("❌ Invalid data: " + data);
    }

    public static void main(String[] args) {

        System.out.println("=== Day 22 Practice Tasks ===\n");

        // --- Exercise101 ---
        InnerClassExamples outer = new InnerClassExamples();
        InnerClassExamples.Inner inner = outer.new Inner();
        inner.display();

        // --- Exercise102 ---
        Config.printConfig();

        // --- Exercise103 ---
        outer.validateData("Suresh");
        outer.validateData("a");

        // --- Exercise104: Anonymous Inner Class implementing Interface ---
        System.out.println("\n4️⃣ Exercise104 – Anonymous Inner Class (Interface Implementation)");
        TestExecutor executor = new TestExecutor() {
            @Override
            public void runTest() {
                System.out.println("Running tests using Anonymous Inner Class!");
            }
        };
        executor.runTest();

        // --- Exercise105: Bonus 🎯 Anonymous Inner Class with Thread ---
        System.out.println("\n5️⃣ Exercise105 – Anonymous Inner Class Thread");
        Thread t = new Thread() {
            @Override
            public void run() {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread message #" + i + " running...");
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("Thread completed!");
            }
        };
        t.start();
    }
}

// --- Interface for Exercise104 ---
interface TestExecutor {
    void runTest();
}
