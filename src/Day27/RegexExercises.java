package Day27;

import java.util.regex.*;
import java.util.*;

public class RegexExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 27 Practice Tasks ===\n");

        // --- Exercise126: Find all numbers in a string ---
        System.out.println("1️⃣ Exercise126 – Find All Numbers");
        String mixedText = "Order 123 shipped on 2025-11-04, tracking ID 98765.";
        Pattern numPattern = Pattern.compile("\\d+");
        Matcher numMatcher = numPattern.matcher(mixedText);
        System.out.print("Numbers found: ");
        while (numMatcher.find()) {
            System.out.print(numMatcher.group() + " ");
        }
        System.out.println();

        // --- Exercise127: Validate Email & Phone ---
        System.out.println("\n2️⃣ Exercise127 – Validate Email & Phone");
        String email = "suresh.qa@example.com";
        String phone = "+1-224-555-7890";

        boolean isEmailValid = email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$");
        boolean isPhoneValid = phone.matches("^\\+?\\d{1,3}[- ]?\\d{3}[- ]?\\d{3}[- ]?\\d{4}$");

        System.out.println("Email valid? " + isEmailValid);
        System.out.println("Phone valid? " + isPhoneValid);

        // --- Exercise128: Extract words starting with A/a ---
        System.out.println("\n3️⃣ Exercise128 – Extract Words Starting with 'A' or 'a'");
        String sentence = "Automation in Action allows Agile testers amazing accuracy.";
        Pattern aWordPattern = Pattern.compile("\\b[Aa]\\w+");
        Matcher aWordMatcher = aWordPattern.matcher(sentence);
        System.out.print("Words found: ");
        while (aWordMatcher.find()) {
            System.out.print(aWordMatcher.group() + " ");
        }
        System.out.println();

        // --- Exercise129: Extract Order ID using Groups ---
        System.out.println("\n4️⃣ Exercise129 – Extract Order ID");
        String orderText = "Customer placed order #ORD4567 successfully on 04-Nov.";
        Pattern orderPattern = Pattern.compile("#(ORD\\d{4})");
        Matcher orderMatcher = orderPattern.matcher(orderText);
        if (orderMatcher.find()) {
            System.out.println("Full Match: " + orderMatcher.group(0));
            System.out.println("Order ID: " + orderMatcher.group(1));
        } else {
            System.out.println("No order ID found!");
        }

        // --- Exercise130 (Bonus 🎯): Extract Auth Token from JSON ---
        System.out.println("\n5️⃣ Exercise130 – Extract Auth Token from JSON");
        String jsonResponse = "{ \"status\": \"success\", \"token\": \"abc123xyz789token456\" }";
        Pattern tokenPattern = Pattern.compile("\"token\"\\s*:\\s*\"([^\"]+)\"");
        Matcher tokenMatcher = tokenPattern.matcher(jsonResponse);
        if (tokenMatcher.find()) {
            System.out.println("Extracted Token: " + tokenMatcher.group(1));
        } else {
            System.out.println("Token not found!");
        }
    }
}
