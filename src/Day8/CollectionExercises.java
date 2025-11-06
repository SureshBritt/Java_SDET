package Day8;

import java.util.*;

public class CollectionExercises {

    // --- 4. Generics Demo ---
    public static <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("=== Day 8 Practice Tasks ===\n");

        // --- 1. List Demo ---
        System.out.println("1️⃣ ArrayList Demo:");
        List<String> cities = new ArrayList<>();
        cities.add("New York");
        cities.add("London");
        cities.add("Tokyo");
        cities.add("Paris");
        cities.add("Delhi");

        System.out.println("Cities:");
        for (String city : cities) {
            System.out.println("- " + city);
        }

        // --- 2. Set Demo ---
        System.out.println("\n2️⃣ HashSet Demo:");
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);  // duplicate
        numbers.add(10);  // duplicate

        System.out.println("Set elements (duplicates removed): " + numbers);

        // --- 3. Map Demo ---
        System.out.println("\n3️⃣ HashMap Demo:");
        Map<String, Integer> employees = new HashMap<>();
        employees.put("Suresh", 70000);
        employees.put("Anita", 85000);
        employees.put("John", 65000);
        employees.put("Maya", 90000);

        for (Map.Entry<String, Integer> e : employees.entrySet()) {
            System.out.println(e.getKey() + " → $" + e.getValue());
        }

        // --- 4. Generics Demo ---
        System.out.println("\n4️⃣ Generics Demo:");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        List<String> langs = Arrays.asList("Java", "Python", "C++");
        System.out.print("Numbers: ");
        printList(nums);
        System.out.print("Languages: ");
        printList(langs);

        // --- 5. Bonus 🎯 Sorting List ---
        System.out.println("\n5️⃣ Sorting List:");
        List<Integer> list = new ArrayList<>(Arrays.asList(45, 12, 89, 33, 7, 65));
        System.out.println("Before Sorting: " + list);
        Collections.sort(list);
        System.out.println("After Sorting:  " + list);
    }
}
