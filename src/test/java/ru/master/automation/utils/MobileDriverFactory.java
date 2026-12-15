package ru.master.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import ru.master.automation.config.TestConfig;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class MobileDriverFactory {
    private MobileDriverFactory() {
    }

    public static AndroidDriver createDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(TestConfig.androidDeviceName())
                .setAppPackage(TestConfig.androidAppPackage())
                .setAppActivity(TestConfig.androidAppActivity())
                .setNoReset(true)
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        return new AndroidDriver(URI.create(TestConfig.appiumServerUrl()).toURL(), options);
    }
}
