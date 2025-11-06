package Day19;

public class StringExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 19 Practice Tasks ===\n");

        // --- Exercise86: String immutability ---
        System.out.println("1️⃣ Exercise86 – String Immutability");
        String text = "Hello";
        text.concat(" World"); // not assigned back
        System.out.println("After concat (without assignment): " + text);
        text = text.concat(" World"); // assign result
        System.out.println("After concat (with assignment): " + text);

        // --- Exercise87: equals() vs == ---
        System.out.println("\n2️⃣ Exercise87 – equals() vs == Comparison");
        String s1 = new String("Suresh");
        String s2 = new String("Suresh");
        String s3 = "Suresh";
        String s4 = "Suresh";
        System.out.println("Using equals(): " + s1.equals(s2)); // compares values
        System.out.println("Using == (s1 vs s2): " + (s1 == s2)); // compares references
        System.out.println("Using == (s3 vs s4): " + (s3 == s4)); // true (same pool object)

        // --- Exercise88: StringBuilder dynamic log ---
        System.out.println("\n3️⃣ Exercise88 – StringBuilder Log Message");
        StringBuilder log = new StringBuilder();
        log.append("[INFO] Test Started: ").append("LoginTest").append("\n");
        log.append("[STEP] Enter username\n");
        log.append("[STEP] Enter password\n");
        log.append("[PASS] Login successful!");
        System.out.println(log);

        // --- Exercise89: Extract username from message ---
        System.out.println("\n4️⃣ Exercise89 – Extract Username");
        String message = "Login: suresh_automation";
        String username = message.substring(message.indexOf(":") + 2);
        System.out.println("Extracted Username: " + username);

        // --- Exercise90 (Bonus 🎯): Split & Join CSV of names ---
        System.out.println("\n5️⃣ Exercise90 – Split & Join CSV");
        String csv = "Suresh,Anita,John,Maya,Arun";
        String[] names = csv.split(",");
        String joined = String.join(" | ", names);
        System.out.println("Original CSV: " + csv);
        System.out.println("After join with \" | \": " + joined);
    }
}
