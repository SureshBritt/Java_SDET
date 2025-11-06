package Day18;

public class WrapperExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 18 Practice Tasks ===\n");

        // --- Exercise81: Manual Boxing & Unboxing ---
        System.out.println("1️⃣ Exercise81 – Manual Boxing/Unboxing");
        int primitiveNum = 100;
        Integer boxedNum = Integer.valueOf(primitiveNum); // Boxing
        int unboxedNum = boxedNum.intValue();             // Unboxing
        System.out.println("Original int: " + primitiveNum);
        System.out.println("Boxed Integer: " + boxedNum);
        System.out.println("Unboxed int: " + unboxedNum);

        // --- Exercise82: Autoboxing & Unboxing ---
        System.out.println("\n2️⃣ Exercise82 – Autoboxing/Unboxing");
        Integer autoBoxed = 200;   // Autoboxing
        int autoUnboxed = autoBoxed; // Auto unboxing
        System.out.println("Autoboxed Integer: " + autoBoxed);
        System.out.println("Auto-Unboxed int: " + autoUnboxed);

        // --- Exercise83: String to int conversion ---
        System.out.println("\n3️⃣ Exercise83 – String to int conversion");
        String numStr = "300";
        int value = Integer.parseInt(numStr);
        System.out.println("String value: \"" + numStr + "\"");
        System.out.println("Double the value: " + (value * 2));

        // --- Exercise84: Character check ---
        System.out.println("\n4️⃣ Exercise84 – Character class checks");
        char c1 = 'A';
        char c2 = '5';
        System.out.println(c1 + " is a letter? " + Character.isLetter(c1));
        System.out.println(c2 + " is a digit? " + Character.isDigit(c2));
        System.out.println("Lowercase of 'A': " + Character.toLowerCase(c1));

        // --- Exercise85 (Bonus 🎯): Validate numeric API response ---
        System.out.println("\n5️⃣ Exercise85 – Validate Numeric API Response");
        String apiResponse = "250"; // pretend this came from API as a String
        int statusCode = Integer.parseInt(apiResponse);
        if (statusCode == 200) {
            System.out.println("✅ API call successful (code " + statusCode + ")");
        } else if (statusCode >= 400) {
            System.out.println("❌ API error with code: " + statusCode);
        } else {
            System.out.println("ℹ Response received, status code: " + statusCode);
        }
    }
}
