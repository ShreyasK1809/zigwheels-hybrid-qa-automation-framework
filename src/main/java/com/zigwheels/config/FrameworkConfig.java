package com.zigwheels.config;

public final class FrameworkConfig {
    private FrameworkConfig() {}

    public static String baseUrl() {
        return System.getProperty("baseUrl",
                System.getenv().getOrDefault("BASE_URL", "https://www.zigwheels.com/"));
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless",
                System.getenv().getOrDefault("HEADLESS", "true")));
    }

    public static int timeoutSeconds() {
        return Integer.parseInt(System.getProperty("timeout",
                System.getenv().getOrDefault("TIMEOUT_SECONDS", "15")));
    }
}
