package config;

public final class FrameworkConfig {
    private FrameworkConfig() {}

    public static final String BASE_URL =
            System.getProperty("baseUrl", "https://www.zigwheels.com/");
    public static final boolean HEADLESS =
            Boolean.parseBoolean(System.getProperty("headless", "true"));
    public static final int EXPLICIT_WAIT_SECONDS =
            Integer.parseInt(System.getProperty("waitSeconds", "15"));
    public static final String BROWSER =
            System.getProperty("browser", "chrome").trim().toLowerCase();
}
