package Day21;

public final class FrameworkConstants {

    // --- Exercise100: Common constants for test frameworks ---
    public static final String BASE_URL = "https://automation.practice.com";
    public static final String REPORTS_PATH = "./reports/";
    public static final String DRIVER_PATH = "./drivers/";
    public static final int TIMEOUT = 30;

    private FrameworkConstants() {
        // private constructor to prevent instantiation
    }

    static {
        System.out.println("⚙️ FrameworkConstants Loaded Successfully!");
    }
}
