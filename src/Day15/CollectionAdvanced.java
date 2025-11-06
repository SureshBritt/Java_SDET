package Day15;

import java.util.*;

public class CollectionAdvanced {
    public static void main(String[] args) {

        System.out.println("=== Day 15 Practice Tasks ===\n");

        // --- Exercise66: LinkedList of Tools ---
        System.out.println("1️⃣ Exercise66 – LinkedList of Tools");
        LinkedList<String> tools = new LinkedList<>();
        tools.add("Selenium");
        tools.add("Cypress");
        tools.add("Playwright");
        tools.add("Postman");
        System.out.println("Tools: " + tools);

        tools.addFirst("JMeter"); // add at beginning
        tools.addLast("RestAssured"); // add at end
        System.out.println("After additions: " + tools);

        tools.remove("Cypress"); // remove by value
        System.out.println("After removing 'Cypress': " + tools);

        System.out.println("First tool: " + tools.getFirst());
        System.out.println("Last tool: " + tools.getLast());

        // --- Exercise67: TreeSet of Integers ---
        System.out.println("\n2️⃣ Exercise67 – TreeSet of Integers");
        TreeSet<Integer> nums = new TreeSet<>();
        nums.add(45);
        nums.add(12);
        nums.add(89);
        nums.add(45); // duplicate ignored
        nums.add(23);
        System.out.println("Sorted Unique Values: " + nums);

        // --- Exercise68: TreeMap of Employee Names & IDs ---
        System.out.println("\n3️⃣ Exercise68 – TreeMap of Employee Names & IDs");
        TreeMap<String, Integer> empMap = new TreeMap<>();
        empMap.put("Suresh", 101);
        empMap.put("Anita", 104);
        empMap.put("John", 102);
        empMap.put("Maya", 103);
        System.out.println("Employees (Sorted by Name):");
        for (Map.Entry<String, Integer> e : empMap.entrySet()) {
            System.out.println("Name: " + e.getKey() + " → ID: " + e.getValue());
        }

        // --- Exercise69: Iterator over a List of Browsers ---
        System.out.println("\n4️⃣ Exercise69 – Iterator over List of Browsers");
        List<String> browsers = new ArrayList<>(Arrays.asList("Chrome", "Firefox", "Edge", "Safari"));
        Iterator<String> it = browsers.iterator();
        while (it.hasNext()) {
            System.out.println("Browser: " + it.next());
        }

        // --- Exercise70 (Bonus 🎯): TreeMap of Test Cases by Priority ---
        System.out.println("\n5️⃣ Exercise70 – TreeMap of Test Cases by Priority");
        TreeMap<Integer, String> testCases = new TreeMap<>();
        testCases.put(3, "Checkout Page Validation");
        testCases.put(1, "Login with Valid Credentials");
        testCases.put(4, "Order History Verification");
        testCases.put(2, "Add to Cart Functionality");

        System.out.println("Test Cases (Sorted by Priority):");
        for (Map.Entry<Integer, String> e : testCases.entrySet()) {
            System.out.println("Priority " + e.getKey() + " → " + e.getValue());
        }
    }
}
