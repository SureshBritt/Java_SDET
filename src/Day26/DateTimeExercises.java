package Day26;

import java.io.IOException;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DateTimeExercises {
    public static void main(String[] args) {

        System.out.println("=== Day 26 Practice Tasks ===\n");

        // --- Exercise121: Print today's date and time ---
        System.out.println("1️⃣ Exercise121 – Today's Date & Time");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current DateTime: " + now);

        // --- Exercise122: Add 7 days ---
        System.out.println("\n2️⃣ Exercise122 – Add 7 Days");
        LocalDateTime nextWeek = now.plusDays(7);
        System.out.println("After 7 days: " + nextWeek);

        // --- Exercise123: Months between two LocalDates ---
        System.out.println("\n3️⃣ Exercise123 – Months Between Two Dates");
        LocalDate start = LocalDate.of(2024, 5, 1);
        LocalDate end = LocalDate.of(2025, 11, 1);
        Period period = Period.between(start, end);
        System.out.println("Start Date: " + start);
        System.out.println("End Date:   " + end);
        System.out.println("Months between: " + (period.getYears() * 12 + period.getMonths()));

        // --- Exercise124: Measure code execution time ---
        System.out.println("\n4️⃣ Exercise124 – Measure Code Execution Time");
        Instant startTime = Instant.now();
        // Simulate work (e.g., loop or delay)
        for (int i = 1; i <= 5; i++) {
            System.out.println("Processing step " + i + "...");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        System.out.println("Execution Time: " + duration.toMillis() + " ms");

        // --- Exercise125 (Bonus 🎯): Format and log date-time ---
        System.out.println("\n5️⃣ Exercise125 – Format & Log Date-Time");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");
        String formattedDate = now.format(formatter);
        System.out.println("Formatted Date-Time: " + formattedDate);

        Path logFile = Paths.get("date_time_log.txt");
        String logMessage = "Log Entry at " + formattedDate + " | Execution Duration: " + duration.toMillis() + " ms";

        try {
            Files.write(logFile, List.of(logMessage), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("✅ Log written to " + logFile.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing log: " + e.getMessage());
        }
    }
}
