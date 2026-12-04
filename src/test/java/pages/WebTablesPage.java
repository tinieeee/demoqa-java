package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;


//  POM for the DemoQA Web Tables module.
//  Encapsulates all web element locators and user interactions for inspecting
//  the initial table state, editing employee records, and verifying persistence.

public class WebTablesPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Toolbar and HTML table locators
    private final By addButton = By.id("addNewRecordButton");
    private final By searchBox = By.id("searchBox");
    private final By table = By.tagName("table");

    // Pagination control locators that can be found below the table
    private final By firstButton = By.xpath("//button[text()='First']");
    private final By previousButton = By.xpath("//button[text()='Previous']");
    private final By nextButton = By.xpath("//button[text()='Next']");
    private final By lastButton = By.xpath("//button[text()='Last']");
    private final By pageSizeSelect = By.xpath("//select[contains(@class,'form-control') and contains(.,'Show 10')]");

    // Registration modal input field and submit button locators
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By ageInput = By.id("age");
    private final By salaryInput = By.id("salary");
    private final By departmentInput = By.id("department");
    private final By submitButton = By.id("submit");

    // Initializes WebDriver and an explicit wait to handle dynamic DOM updates safely
    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verifies that the toolbar, table container, baseline employee records,
    // row level Edit/Delete icons, and pagination controls are visible upon page load.

    public void verifyInitialPageState(List<String> expectedNames) {
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(addButton)).isDisplayed());
        assertTrue(driver.findElement(searchBox).isDisplayed());
        assertTrue(driver.findElement(table).isDisplayed());

        // Iterate through expected default records and verify row visibility along with action icons
        for (String name : expectedNames) {
            By rowLocator = By.xpath("//tbody/tr[contains(., '" + name + "')]");
            WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));
            assertTrue(row.isDisplayed());
            assertTrue(row.findElement(By.cssSelector("span[title='Edit']")).isDisplayed());
            assertTrue(row.findElement(By.cssSelector("span[title='Delete']")).isDisplayed());
        }

        // Verify all pagination buttons and the rows per page dropdown are rendered
        assertTrue(driver.findElement(firstButton).isDisplayed());
        assertTrue(driver.findElement(previousButton).isDisplayed());
        assertTrue(driver.findElement(nextButton).isDisplayed());
        assertTrue(driver.findElement(lastButton).isDisplayed());
        assertTrue(driver.findElement(pageSizeSelect).isDisplayed());
    }

    
    //  Locates an existing employee row by current name, opens the Edit modal,
    //  clears and updates all input fields, and submits the form.
    public void editRecord(String currentName, String firstName, String lastName, String email,
                           String age, String salary, String department) {
        By editIconLocator = By.xpath("//tbody/tr[contains(., '" + currentName + "')]//span[@title='Edit']");
        WebElement editIcon = wait.until(ExpectedConditions.elementToBeClickable(editIconLocator));

        // Center the Edit icon in the viewport so floating page banners do not intercept the click
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", editIcon);
        editIcon.click();

        // Wait for the registration modal to open then clear each field before entering updated values
        WebElement firstInput = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        firstInput.clear();
        firstInput.sendKeys(firstName);

        WebElement lastInput = driver.findElement(lastNameInput);
        lastInput.clear();
        lastInput.sendKeys(lastName);

        WebElement mailInput = driver.findElement(emailInput);
        mailInput.clear();
        mailInput.sendKeys(email);

        WebElement ageField = driver.findElement(ageInput);
        ageField.clear();
        ageField.sendKeys(age);

        WebElement salaryField = driver.findElement(salaryInput);
        salaryField.clear();
        salaryField.sendKeys(salary);

        WebElement deptField = driver.findElement(departmentInput);
        deptField.clear();
        deptField.sendKeys(department);

        // Submit the modal form and wait until the modal closes before verifying table updates
        driver.findElement(submitButton).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(submitButton));
    }

  
    //Locates the updated employee row by unique email address and asserts
    //that all edited fieldspersisted and displayed in the table.
    public void verifyRecordInTable(String firstName, String lastName, String email,
                                    String age, String salary, String department) {
        By updatedRowLocator = By.xpath("//tbody/tr[contains(., '" + email + "')]");
        WebElement updatedRow = wait.until(ExpectedConditions.visibilityOfElementLocated(updatedRowLocator));
        String rowText = updatedRow.getText();

        assertTrue(rowText.contains(firstName));
        assertTrue(rowText.contains(lastName));
        assertTrue(rowText.contains(age));
        assertTrue(rowText.contains(salary));
        assertTrue(rowText.contains(department));
    }
}
