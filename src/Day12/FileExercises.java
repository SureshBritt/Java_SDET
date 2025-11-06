package Day12;

import java.io.*;

public class FileExercises {
    public static void main(String[] args) throws IOException {

        System.out.println("=== Day 12 Practice Tasks ===\n");

        // --- Exercise52: Create a new file and print its details ---
        System.out.println("1️⃣ Exercise52 – Create File & Print Details");
        File file = new File("sample.txt");
        if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
        } else {
            System.out.println("File already exists.");
        }
        System.out.println("Absolute Path: " + file.getAbsolutePath());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Size: " + file.length() + " bytes");

        // --- Exercise53: Create a directory and list all files in it ---
        System.out.println("\n2️⃣ Exercise53 – Directory Creation & Listing");
        File dir = new File("MyFiles");
        if (!dir.exists()) {
            dir.mkdir();
            System.out.println("Directory created: " + dir.getName());
        }

        // Create few files inside directory
        new File(dir, "file1.txt").createNewFile();
        new File(dir, "file2.txt").createNewFile();
        new File(dir, "image.png").createNewFile();

        System.out.println("Files inside " + dir.getName() + ":");
        String[] files = dir.list();
        if (files != null) {
            for (String f : files) {
                System.out.println(" - " + f);
            }
        }

        // --- Exercise54: Write text to a file and read it back ---
        System.out.println("\n3️⃣ Exercise54 – Write & Read File");
        FileWriter writer = new FileWriter("note.txt");
        writer.write("Learning Java File Handling — Day 12!");
        writer.close();
        System.out.println("Text written to note.txt");

        BufferedReader reader = new BufferedReader(new FileReader("note.txt"));
        String line;
        System.out.print("File content: ");
        while ((line = reader.readLine()) != null) {
            System.out.print(line);
        }
        reader.close();

        // --- Exercise55: Rename and delete a file ---
        System.out.println("\n\n4️⃣ Exercise55 – Rename & Delete File");
        File oldFile = new File("note.txt");
        File newFile = new File("renamed_note.txt");

        if (oldFile.renameTo(newFile)) {
            System.out.println("File renamed to: " + newFile.getName());
        }

        if (newFile.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Unable to delete file.");
        }

        // --- Exercise56: Bonus 🎯 – List only .txt files using filter ---
        System.out.println("\n5️⃣ Exercise56 – List only .txt Files");
        File[] txtFiles = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".txt"));
        if (txtFiles != null && txtFiles.length > 0) {
            System.out.println("Text files in directory:");
            for (File f : txtFiles) {
                System.out.println(" - " + f.getName());
            }
        } else {
            System.out.println("No .txt files found in directory.");
        }
    }
}
