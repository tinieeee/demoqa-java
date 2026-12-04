package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * CommonActions encapsulates shared WebDriver waits, URL checks,
 * and common page title locators reused across all DemoQA pages.
 */
public class CommonActions {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Shared locator for the <h5> form heading (e.g., "Student Registration Form")
    private final By formTitle = By.tagName("h5");

    public CommonActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verifies the browser has navigated to the expected URL
    public void verifyUrl(String expectedUrl) {
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        assertEquals(expectedUrl, driver.getCurrentUrl());
    }

    // Verifies the <h5> section heading text
    public void verifyFormTitle(String expectedTitle) {
        String actualTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(formTitle)).getText();
        assertEquals(expectedTitle, actualTitle);
    }
}
