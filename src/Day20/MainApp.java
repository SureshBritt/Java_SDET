package Day20;

import Day20.utils.Helper;

// --- Exercise92, 93, 94, 95 ---
enum Environment {
    DEV("https://dev.app.com"),
    QA("https://qa.app.com"),
    PROD("https://prod.app.com");

    private final String url;

    Environment(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }
}

// --- Bonus 🎯 Exercise95: Browser Enum with methods ---
enum Browser {
    CHROME {
        @Override
        public void launch() {
            System.out.println("Launching Chrome browser...");
        }
    },
    FIREFOX {
        @Override
        public void launch() {
            System.out.println("Launching Firefox browser...");
        }
    },
    EDGE {
        @Override
        public void launch() {
            System.out.println("Launching Edge browser...");
        }
    };

    public abstract void launch();
}

public class MainApp {
    public static void main(String[] args) {

        System.out.println("=== Day 20 Practice Tasks ===\n");

        // --- Exercise91: Call Helper from utils package ---
        System.out.println("1️⃣ Exercise91 – Package & Helper Class");
        Helper.greet("Suresh");

        // --- Exercise92: Enum basic values ---
        System.out.println("\n2️⃣ Exercise92 – Enum: Environment Values");
        for (Environment env : Environment.values()) {
            System.out.println("Environment: " + env);
        }

        // --- Exercise93: Enum with URLs ---
        System.out.println("\n3️⃣ Exercise93 – Enum with URLs");
        for (Environment env : Environment.values()) {
            System.out.println(env + " URL → " + env.getUrl());
        }

        // --- Exercise94: Enum in Switch ---
        System.out.println("\n4️⃣ Exercise94 – Enum in Switch Statement");
        Environment currentEnv = Environment.QA;
        switch (currentEnv) {
            case DEV -> System.out.println("Config: Running tests on Dev Server (" + currentEnv.getUrl() + ")");
            case QA -> System.out.println("Config: Running regression suite on QA Server (" + currentEnv.getUrl() + ")");
            case PROD -> System.out.println("Config: Running smoke tests on Production (" + currentEnv.getUrl() + ")");
        }

        // --- Exercise95 (Bonus 🎯): Browser Enum Methods ---
        System.out.println("\n5️⃣ Exercise95 – Browser Enum with Methods");
        Browser browser = Browser.CHROME;
        Helper.log("Selected Browser: " + browser);
        browser.launch();

        System.out.println("\nLaunching all browsers for demo:");
        for (Browser b : Browser.values()) {
            b.launch();
        }
    }
}
