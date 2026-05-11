package com.amalw.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import com.amalw.config.ConfigManager;
import com.amalw.enums.BrowserType;
import com.amalw.exceptions.FrameworkException;
import com.amalw.reports.ExtentLogger;
import com.amalw.reports.ExtentTestManager;

/* DriverFactory creates and manages thread-safe WebDriver instances */
public final class DriverFactory {

	private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	private DriverFactory() {
	}

	// Returns the WebDriver instance associated with the current thread
	public static WebDriver getDriver() {
		if (tlDriver.get() == null) {
			throw new FrameworkException("Driver not initialized!");
		}
		return tlDriver.get();
	}

	// Initializes WebDriver based on the specified browser type
	public static void initDriver(String browserName) {

		if (tlDriver.get() != null) {
			ExtentLogger.driver("WebDriver session already exists for current thread");
			return;
		}
		// If no browser name is passed, get it from properties file
		String browserValue = (browserName == null || browserName.isBlank()) ? ConfigManager.get("browser")
				: browserName;

		ExtentLogger.driver("Browser resolved: " + browserValue);

		// Convert the browser string value into a BrowserType enum
		BrowserType browser = BrowserType.from(browserValue);

		boolean headless = ConfigManager.getBoolean("headless", false);

		WebDriver driver = BrowserManager.createDriver(browser, headless);

		// Apply additional configurations to the driver
		configureDriver(driver, headless);

		tlDriver.set(driver);

		ExtentLogger.driver("WebDriver initialized successfully");

	}

	private static void configureDriver(WebDriver driver, boolean headless) {

		if (!headless) {
			driver.manage().window().maximize();
		}
		// Disable implicit wait to avoid the conflicts
		driver.manage().timeouts().implicitlyWait(Duration.ZERO);

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigManager.getInt("pageLoadTimeout", 60)));

		ExtentLogger.driver("Browser session configured successfully");
	}

	// Quits the driver and removes it from ThreadLocal storage
	public static void quitDriver() {

		ExtentLogger.driver("Closing WebDriver session");

		WebDriver driver = tlDriver.get();
		if (driver != null) {
			driver.quit();
			tlDriver.remove();
			ExtentLogger.driver("WebDriver session closed successfully");
		}
	}
}