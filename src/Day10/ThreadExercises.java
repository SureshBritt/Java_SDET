package Day10;

public class ThreadExercises {

    // ---------- Exercise42: extend Thread + sleep ----------
    static class MyThread extends Thread {
        public MyThread(String name) { super(name); }
        @Override public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println(getName() + " run #" + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
    }

    // ---------- Exercise43: Runnable (two messages) ----------
    static class MessagePrinter implements Runnable {
        private final String msg;
        public MessagePrinter(String msg) { this.msg = msg; }
        @Override public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println(Thread.currentThread().getName() + ": " + msg + " (" + i + ")");
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {
                System.out.println("Interrupted: " + Thread.currentThread().getName());
            }
        }
    }

    // ---------- Exercise44: join() demo ----------
    static class JoinDemo extends Thread {
        @Override public void run() {
            try {
                System.out.println("Child thread starting…");
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Child step " + i);
                    Thread.sleep(600);
                }
                System.out.println("Child thread finished.");
            } catch (InterruptedException e) {
                System.out.println("Child interrupted");
            }
        }
    }

    // ---------- Exercise45: shared counter (no sync) ----------
    static class CounterUnsafe extends Thread {
        static int counter = 0;                // shared, not synchronized
        @Override public void run() {
            for (int i = 0; i < 1000; i++) {
                counter++;                     // race condition here
            }
        }
    }

    // ---------- Exercise46: synchronized fix ----------
    static class CounterSafe extends Thread {
        static int counter = 0;                // shared, protected via sync
        // method-level lock on Class object since it's static
        static synchronized void inc() { counter++; }
        @Override public void run() {
            for (int i = 0; i < 1000; i++) {
                inc();                         // atomic increment now
            }
        }
    }

    // ---------- main driver ----------
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Exercise42 ===");
        Thread tA = new MyThread("Thread-A");
        Thread tB = new MyThread("Thread-B");
        tA.start(); tB.start();
        tA.join();  tB.join();

        System.out.println("\n=== Exercise43 ===");
        Thread r1 = new Thread(new MessagePrinter("Learning Java Threads"), "Msg-1");
        Thread r2 = new Thread(new MessagePrinter("Practicing Runnable"), "Msg-2");
        r1.start(); r2.start();
        r1.join();  r2.join();

        System.out.println("\n=== Exercise44 ===");
        Thread child = new JoinDemo();
        child.start();
        child.join();                                  // main waits for child
        System.out.println("Main resumes after join().");

        System.out.println("\n=== Exercise45 (No Synchronization) ===");
        CounterUnsafe.counter = 0;
        Thread u1 = new CounterUnsafe();
        Thread u2 = new CounterUnsafe();
        Thread u3 = new CounterUnsafe();
        u1.start(); u2.start(); u3.start();
        u1.join();  u2.join();  u3.join();
        System.out.println("Expected = 3000");
        System.out.println("Actual   = " + CounterUnsafe.counter + "  (likely < 3000 due to race)");

        System.out.println("\n=== Exercise46 (Synchronized Fix) ===");
        CounterSafe.counter = 0;
        Thread s1 = new CounterSafe();
        Thread s2 = new CounterSafe();
        Thread s3 = new CounterSafe();
        s1.start(); s2.start(); s3.start();
        s1.join();  s2.join();  s3.join();
        System.out.println("Expected = 3000");
        System.out.println("Actual   = " + CounterSafe.counter + "  (correct with synchronization)");
    }
}
