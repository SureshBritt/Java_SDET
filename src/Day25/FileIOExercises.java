package Day25;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileIOExercises {
    public static void main(String[] args) {
        System.out.println("=== Day 25 Practice Tasks ===\n");

        // --- Exercise116: Read console input ---
        System.out.println("1️⃣ Exercise116 – Read Console Input");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your city: ");
        String city = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        System.out.println("Hello " + name + " from " + city + "! You are " + age + " years old.\n");

        // --- Exercise117: Read contents of an existing file using Scanner ---
        System.out.println("2️⃣ Exercise117 – Read File with Scanner");
        try {
            Path filePath = Paths.get("sample_input.txt");
            // Create file if missing
            if (Files.notExists(filePath)) {
                Files.writeString(filePath, "This is a sample file.\nDay 25 Practice Tasks in Java!");
            }
            Scanner fileScanner = new Scanner(filePath);
            System.out.println("File Contents:");
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // --- Exercise118: Write logs using PrintWriter ---
        System.out.println("\n3️⃣ Exercise118 – Write Logs using PrintWriter");
        try (PrintWriter pw = new PrintWriter(new FileWriter("execution_log.txt", true))) {
            pw.println("===== Execution Log =====");
            pw.println("User: " + name);
            pw.println("Task: File Writing with PrintWriter");
            pw.println("Timestamp: " + new Date());
            pw.println("=========================\n");
            System.out.println("Logs written to execution_log.txt");
        } catch (IOException e) {
            System.out.println("Error writing logs: " + e.getMessage());
        }

        // --- Exercise119: Read & write list of strings using Files API ---
        System.out.println("\n4️⃣ Exercise119 – Files API (List of Strings)");
        Path listFile = Paths.get("data_list.txt");
        List<String> data = Arrays.asList("Selenium", "Cypress", "Playwright", "RestAssured", "JMeter");
        try {
            Files.write(listFile, data);
            System.out.println("Data written to data_list.txt");

            List<String> readData = Files.readAllLines(listFile);
            System.out.println("Read back data:");
            readData.forEach(line -> System.out.println("- " + line));
        } catch (IOException e) {
            System.out.println("Error with Files API: " + e.getMessage());
        }

        // --- Exercise120 (Bonus 🎯): Copy, Move, and Delete a file ---
        System.out.println("\n5️⃣ Exercise120 – Copy, Move, and Delete using Files");
        Path original = Paths.get("data_list.txt");
        Path copyPath = Paths.get("backup_data.txt");
        Path movedPath = Paths.get("moved_data.txt");

        try {
            // Copy
            Files.copy(original, copyPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("✅ File copied to " + copyPath);

            // Move
            Files.move(copyPath, movedPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("🚚 File moved to " + movedPath);

            // Delete
            Files.deleteIfExists(movedPath);
            System.out.println("🗑️ File deleted successfully: " + movedPath);

        } catch (IOException e) {
            System.out.println("Error performing file operations: " + e.getMessage());
        }

        sc.close();
    }
}
