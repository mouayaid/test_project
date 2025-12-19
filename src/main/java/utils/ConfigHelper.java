package utils;

public class ConfigHelper {

    // Set to true for demos/debugging, false for normal test execution
    private static final boolean DEMO_MODE = true; // ← Changez à false pour tests normaux
    private static final int DEMO_PAUSE_MS = 400; // Pause en millisecondes (0.8 seconde)

    public static boolean isDemoMode() {
        return DEMO_MODE;
    }

    public static int getDemoPause() {
        return DEMO_PAUSE_MS;
    }

    /**
     * Pause execution if in demo mode
     * This helps visualize test execution without slowing down production tests
     */
    public static void pauseIfDemoMode() {
        if (DEMO_MODE) {
            try {
                Thread.sleep(DEMO_PAUSE_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Custom pause for demo mode
     */
    public static void pauseIfDemoMode(int milliseconds) {
        if (DEMO_MODE) {
            try {
                Thread.sleep(milliseconds);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}