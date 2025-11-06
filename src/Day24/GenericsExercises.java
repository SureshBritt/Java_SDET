package Day24;

// --- Exercise111: Generic Class Box<T> ---
class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

// --- Exercise112: Generic Method printArray() ---
class ArrayPrinter {
    public static <T> void printArray(T[] array) {
        System.out.print("[ ");
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println("]");
    }
}

// --- Exercise113: Bounded Type <T extends Number> ---
class MathUtil {
    public static <T extends Number> double square(T num) {
        return num.doubleValue() * num.doubleValue();
    }
}

// --- Exercise114: Generic Class Pair<K, V> ---
class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void display() {
        System.out.println("Key: " + key + " | Value: " + value);
    }
}

// --- Exercise115: Bonus 🎯 Generic ApiResponse<T> ---
class ApiResponse<T> {
    private String status;
    private T body;

    public ApiResponse(String status, T body) {
        this.status = status;
        this.body = body;
    }

    public void printResponse() {
        System.out.println("Status: " + status);
        System.out.println("Response Body: " + body);
    }
}

// --- Main Class ---
public class GenericsExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 24 Practice Tasks ===\n");

        // --- Exercise111 ---
        System.out.println("1️⃣ Exercise111 – Generic Class Box<T>");
        Box<String> strBox = new Box<>();
        strBox.set("Automation Learning");
        System.out.println("Box contains: " + strBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println("Box contains: " + intBox.get());

        // --- Exercise112 ---
        System.out.println("\n2️⃣ Exercise112 – Generic Method printArray()");
        Integer[] nums = {1, 2, 3, 4, 5};
        String[] fruits = {"Apple", "Mango", "Banana"};
        System.out.print("Integer Array: ");
        ArrayPrinter.printArray(nums);
        System.out.print("String Array: ");
        ArrayPrinter.printArray(fruits);

        // --- Exercise113 ---
        System.out.println("\n3️⃣ Exercise113 – Bounded Type <T extends Number>");
        System.out.println("Square of 4 = " + MathUtil.square(4));
        System.out.println("Square of 5.5 = " + MathUtil.square(5.5));

        // --- Exercise114 ---
        System.out.println("\n4️⃣ Exercise114 – Generic Pair<K,V>");
        Pair<String, Integer> employee = new Pair<>("Emp_ID", 101);
        Pair<String, String> config = new Pair<>("Environment", "QA");
        employee.display();
        config.display();

        // --- Exercise115 (Bonus 🎯) ---
        System.out.println("\n5️⃣ Exercise115 – Generic ApiResponse<T>");
        ApiResponse<String> api1 = new ApiResponse<>("SUCCESS", "User created successfully.");
        api1.printResponse();

        ApiResponse<Integer> api2 = new ApiResponse<>("ERROR", 404);
        api2.printResponse();
    }
}
