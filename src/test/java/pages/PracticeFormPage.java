package pages;

import data.StudentData.StudentProfile;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// POM for DemoQA Student Registration Form.

public class PracticeFormPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Text & Date Input Locators
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By mobileInput = By.id("userNumber");
    private final By dobInput = By.id("dateOfBirthInput");
    private final By subjectsInput = By.id("subjectsInput");
    private final By uploadPictureInput = By.id("uploadPicture");
    private final By addressInput = By.id("currentAddress");

    // Radio & Checkbox Visible Label Locators
    private final By maleRadioLabel = By.cssSelector("label[for='gender-radio-1']");
    private final By femaleRadioLabel = By.cssSelector("label[for='gender-radio-2']");
    private final By otherRadioLabel = By.cssSelector("label[for='gender-radio-3']");
    private final By sportsCheckboxLabel = By.cssSelector("label[for='hobbies-checkbox-1']");
    private final By readingCheckboxLabel = By.cssSelector("label[for='hobbies-checkbox-2']");
    private final By musicCheckboxLabel = By.cssSelector("label[for='hobbies-checkbox-3']");

    // Dropdown & Submit Locators
    private final By stateContainer = By.id("state");
    private final By cityContainer = By.id("city");
    private final By submitButton = By.id("submit");

    // Confirmation Modal Locators
    private final By modalTitle = By.id("example-modal-sizes-title-lg");
    private final By modalTable = By.cssSelector(".table-responsive");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verifies all form inputs, radio buttons, checkboxes, dropdowns, and Submit button on load
    public void verifyInitialPageState() {
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).isDisplayed());
        assertTrue(driver.findElement(lastNameInput).isDisplayed());
        assertTrue(driver.findElement(emailInput).isDisplayed());
        assertTrue(driver.findElement(mobileInput).isDisplayed());
        assertTrue(driver.findElement(dobInput).isDisplayed());
        assertTrue(driver.findElement(subjectsInput).isDisplayed());
        assertTrue(driver.findElement(uploadPictureInput).isDisplayed());
        assertTrue(driver.findElement(addressInput).isDisplayed());

        assertTrue(driver.findElement(maleRadioLabel).isDisplayed());
        assertTrue(driver.findElement(femaleRadioLabel).isDisplayed());
        assertTrue(driver.findElement(otherRadioLabel).isDisplayed());

        assertTrue(driver.findElement(sportsCheckboxLabel).isDisplayed());
        assertTrue(driver.findElement(readingCheckboxLabel).isDisplayed());
        assertTrue(driver.findElement(musicCheckboxLabel).isDisplayed());

        assertTrue(driver.findElement(stateContainer).isDisplayed());
        assertTrue(driver.findElement(cityContainer).isDisplayed());
        assertTrue(driver.findElement(submitButton).isDisplayed());
    }

    // Fills out all student registration fields and submits the form
    public void fillAndSubmitForm(StudentProfile student, String resourceFileName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(student.firstName());
        driver.findElement(lastNameInput).sendKeys(student.lastName());
        driver.findElement(emailInput).sendKeys(student.email());

        // Click the visible label matching the student's gender
        WebElement genderLabel = driver.findElement(By.xpath("//label[text()='" + student.gender() + "']"));
        scrollToCenter(genderLabel);
        genderLabel.click();

        driver.findElement(mobileInput).sendKeys(student.mobile());

        // Select existing Date of Birth text with Ctrl+A, overwrite, and press Escape to close calendar without submitting
        WebElement dobField = driver.findElement(dobInput);
        dobField.click();
        dobField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dobField.sendKeys(student.dob());
        dobField.sendKeys(Keys.ESCAPE);

        // Type each subject and click the matching option role
        WebElement subjField = driver.findElement(subjectsInput);
        scrollToCenter(subjField);
        for (String subject : student.subjects()) {
            subjField.click();
            subjField.sendKeys(subject);
            By optionLocator = By.xpath("//div[@role='option' and text()='" + subject + "']");
            wait.until(ExpectedConditions.elementToBeClickable(optionLocator)).click();
        }

        // Select each hobby checkbox via its visible label
        for (String hobby : student.hobbies()) {
            WebElement hobbyLabel = driver.findElement(By.xpath("//label[text()='" + hobby + "']"));
            scrollToCenter(hobbyLabel);
            hobbyLabel.click();
        }

        // Resolve the absolute path of the image in src/test/resources and upload it
        String absoluteFilePath = Paths.get("src", "test", "resources", resourceFileName)
                .toAbsolutePath()
                .toString();
        driver.findElement(uploadPictureInput).sendKeys(absoluteFilePath);

        driver.findElement(addressInput).sendKeys(student.address());

        // Open State dropdown and click the matching state option
        WebElement stateBox = driver.findElement(stateContainer);
        scrollToCenter(stateBox);
        stateBox.click();
        By stateOption = By.xpath("//div[@id='state']//div[text()='" + student.state() + "']");
        wait.until(ExpectedConditions.elementToBeClickable(stateOption)).click();

        // Open City dropdown and click the matching city option
        WebElement cityBox = driver.findElement(cityContainer);
        cityBox.click();
        By cityOption = By.xpath("//div[@id='city']//div[text()='" + student.city() + "']");
        wait.until(ExpectedConditions.elementToBeClickable(cityOption)).click();

        // Scroll to Submit button and click
        WebElement submitBtn = driver.findElement(submitButton);
        scrollToCenter(submitBtn);
        submitBtn.click();
    }

    // Asserts that the confirmation modal opens and displays all submitted student details
    public void verifySubmission(StudentProfile student, String expectedFileName) {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
        assertEquals("Thanks for submitting the form", title.getText());

        String tableText = driver.findElement(modalTable).getText();
        assertTrue(tableText.contains(student.firstName() + " " + student.lastName()));
        assertTrue(tableText.contains(student.email()));
        assertTrue(tableText.contains(student.gender()));
        assertTrue(tableText.contains(student.mobile()));
        assertTrue(tableText.contains(String.join(", ", student.subjects())));
        assertTrue(tableText.contains(String.join(", ", student.hobbies())));
        assertTrue(tableText.contains(expectedFileName));
        assertTrue(tableText.contains(student.address()));
        assertTrue(tableText.contains(student.state() + " " + student.city()));
    }

    // Helper to center elements in viewport so fixed headers/footers do not block clicks
    private void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
}
