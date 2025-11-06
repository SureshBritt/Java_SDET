package Day13;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.concurrent.TimeUnit;

public class StreamExercises {

    // ---- Exercise57: Copy using FileInputStream/FileOutputStream (unbuffered) ----
    static void copyFileUnbuffered(Path src, Path dst) throws IOException {
        try (FileInputStream fis = new FileInputStream(src.toFile());
             FileOutputStream fos = new FileOutputStream(dst.toFile())) {
            byte[] buf = new byte[1024]; // still "unbuffered" at stream level (no Buffered* wrappers)
            int n;
            while ((n = fis.read(buf)) != -1) {
                fos.write(buf, 0, n);
            }
        }
    }

    // ---- Exercise58: Copy using BufferedInputStream/BufferedOutputStream ----
    static void copyFileBuffered(Path src, Path dst) throws IOException {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(src.toFile()));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dst.toFile()))) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = bis.read(buf)) != -1) {
                bos.write(buf, 0, n);
            }
        }
    }

    // ---- Exercise59: Write & read primitives using DataOutputStream/DataInputStream ----
    static void writePrimitives(Path binPath) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(binPath.toFile()))) {
            dos.writeInt(42);
            dos.writeDouble(3.14159);
            dos.writeBoolean(true);
            dos.writeUTF("Day 13 – primitives"); // modified UTF-8
        }
    }

    static void readPrimitives(Path binPath) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(binPath.toFile()))) {
            int i = dis.readInt();
            double d = dis.readDouble();
            boolean b = dis.readBoolean();
            String s = dis.readUTF();
            System.out.println("Read primitives -> int:" + i + ", double:" + d + ", boolean:" + b + ", utf:'" + s + "'");
        }
    }

    // ---- Helper: Create sample text file to copy ----
    static void createSampleText(Path p, int lines) throws IOException {
        if (Files.notExists(p)) {
            try (BufferedWriter w = Files.newBufferedWriter(p, StandardCharsets.UTF_8)) {
                for (int i = 1; i <= lines; i++) {
                    w.write("This is sample line " + i + " for Day 13 I/O practice.");
                    w.newLine();
                }
            }
        }
    }

    // ---- Exercise61: Time comparison ----
    static long timeMillis(RunnableIO r) throws IOException {
        long start = System.nanoTime();
        r.run();
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
    }

    @FunctionalInterface
    interface RunnableIO { void run() throws IOException; }

    // ---- Exercise60: All methods above already use try-with-resources ----

    public static void main(String[] args) throws Exception {
        System.out.println("=== Day 13 Practice Tasks ===\n");

        Path base = Paths.get("Day13Files");
        Files.createDirectories(base);

        // Prepare input file
        Path src = base.resolve("input.txt");
        createSampleText(src, 20000); // ~large-ish file to see timing difference

        // Exercise57: Unbuffered copy
        System.out.println("1) Exercise57 – Unbuffered copy (FileInputStream/FileOutputStream)");
        Path copyUnbuf = base.resolve("copy_unbuffered.txt");
        long tUnbuf = timeMillis(() -> copyFileUnbuffered(src, copyUnbuf));
        System.out.println("   -> Copied to: " + copyUnbuf.toAbsolutePath());
        System.out.println("   -> Time: " + tUnbuf + " ms");

        // Exercise58: Buffered copy
        System.out.println("\n2) Exercise58 – Buffered copy (BufferedInputStream/BufferedOutputStream)");
        Path copyBuf = base.resolve("copy_buffered.txt");
        long tBuf = timeMillis(() -> copyFileBuffered(src, copyBuf));
        System.out.println("   -> Copied to: " + copyBuf.toAbsolutePath());
        System.out.println("   -> Time: " + tBuf + " ms");

        // Exercise59: Primitives with Data streams
        System.out.println("\n3) Exercise59 – Write & Read primitives (DataOutput/InputStream)");
        Path bin = base.resolve("primitives.bin");
        writePrimitives(bin);
        System.out.println("   -> Wrote primitives to: " + bin.toAbsolutePath());
        readPrimitives(bin);

        // Exercise60: try-with-resources is used in all I/O above

        // Exercise61: Timing comparison
        System.out.println("\n4) Exercise61 (Bonus) – Timing comparison");
        System.out.println("   Unbuffered: " + tUnbuf + " ms");
        System.out.println("   Buffered  : " + tBuf + " ms");
        System.out.println(tBuf <= tUnbuf
                ? "   ✅ Buffered copy is faster or comparable."
                : "   ℹ In this run unbuffered appeared faster (can vary by system).");
    }
}
