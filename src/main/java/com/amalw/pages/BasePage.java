package com.amalw.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.amalw.driver.DriverFactory;
import com.amalw.reports.ExtentLogger;

import java.time.Duration;

/* provides common WebDriver operations */

public abstract class BasePage {

	private WebDriverWait wait;

	private static final int DEFAULT_TIMEOUT = 15;

	protected WebDriver getDriver() {
		return DriverFactory.getDriver();
	}

	// Create WebDriverWait using default timeout
	protected WebDriverWait getWait() {

		if (wait == null) {
			wait = new WebDriverWait(getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
		}
		return wait;
	}

	protected void click(By locator) {
		getWait().until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	protected void type(By locator, String text) {
		WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.clear();
		element.sendKeys(text);
	}

	protected String getText(By locator) {
		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	protected void navigateTo(String url) {
		ExtentLogger.action("Navigate to application URL");
		getDriver().get(url);
	}

	// Check if element is displayed within given timeout
	protected boolean isElementDisplayed(By locator, int timeoutSeconds) {
		try {
			new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutSeconds))
					.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (TimeoutException e) {
			ExtentLogger.validation("Registration success message not displayed");
			return false;
		}
	}

	protected void waitForElementVisible(By locator) {
		getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
}