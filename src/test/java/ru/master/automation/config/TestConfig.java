package ru.master.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Файл config.properties не найден");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private TestConfig() {
    }

    public static String baseUrl() {
        return get("web.base.url");
    }

    public static String browser() {
        return get("browser");
    }

    public static long waitTimeoutSeconds() {
        return Long.parseLong(get("wait.timeout.seconds"));
    }

    public static long pageLoadTimeoutSeconds() {
        return Long.parseLong(get("page.load.timeout.seconds"));
    }

    public static String appiumServerUrl() {
        return get("appium.server.url");
    }

    public static String androidDeviceName() {
        return get("android.device.name");
    }

    public static String androidAppPackage() {
        return get("android.app.package");
    }

    public static String androidAppActivity() {
        return get("android.app.activity");
    }

    public static long mobileWaitTimeoutSeconds() {
        return Long.parseLong(get("mobile.wait.timeout.seconds"));
    }

    private static String get(String key) {
        return System.getProperty(key, PROPERTIES.getProperty(key));
    }
}
