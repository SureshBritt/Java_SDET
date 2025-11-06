package Day14;

import java.util.*;

public class CollectionTasks {
    public static void main(String[] args) {

        System.out.println("=== Day 14 Practice Tasks ===\n");

        // --- Exercise62: List of Fruits using ArrayList ---
        System.out.println("1️⃣ Exercise62 – List of Fruits");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grapes");

        System.out.println("Fruits List:");
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }

        // --- Exercise63: HashSet with duplicate integers ---
        System.out.println("\n2️⃣ Exercise63 – HashSet (duplicates ignored)");
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20); // duplicate
        numbers.add(10); // duplicate
        System.out.println("HashSet elements: " + numbers);

        // --- Exercise64: HashMap of IDs and Names ---
        System.out.println("\n3️⃣ Exercise64 – HashMap of ID–Name");
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Suresh");
        map.put(102, "Anita");
        map.put(103, "John");
        map.put(104, "Maya");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " → Name: " + entry.getValue());
        }

        // --- Exercise65: Sorting and Reversing a List ---
        System.out.println("\n4️⃣ Exercise65 – Sorting and Reversing");
        List<Integer> scores = new ArrayList<>(Arrays.asList(45, 12, 89, 33, 65, 22));
        System.out.println("Original List: " + scores);
        Collections.sort(scores);
        System.out.println("Sorted Ascending: " + scores);
        Collections.reverse(scores);
        System.out.println("Reversed (Descending): " + scores);

        // --- Exercise66: Bonus 🎯 TreeSet Alphabetical Order ---
        System.out.println("\n5️⃣ Exercise66 – TreeSet (Alphabetical Order)");
        Set<String> names = new TreeSet<>();
        names.add("Suresh");
        names.add("Anita");
        names.add("Maya");
        names.add("John");
        names.add("Bob");

        System.out.println("Names (TreeSet – sorted automatically): " + names);
    }
}
