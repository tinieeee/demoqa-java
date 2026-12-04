package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

//POM for DemoQA Select Menu Page.
//Handles all five dropdowns in the page

public class SelectMenuPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Select Value (Group)
    private final By selectValueDropdown = By.id("withOptGroup");

    // Select value (Single)
    private final By selectOneDropdown = By.id("selectOne");

    // Old Style Select Menu
    private final By oldStyleSelect = By.id("oldSelectMenu");

    // Multiselect Drop Down
    private final By multiSelectDropdown = By
            .xpath("//p[contains(., 'Multiselect drop down')]/following-sibling::div[1]");

    // Standard Multi Select
    private final By standardMultiSelect = By.id("cars");

    public SelectMenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verifies all five dropdown controls are visible on page load
    public void verifyInitialPageState() {
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(selectValueDropdown)).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(selectOneDropdown)).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(oldStyleSelect)).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(multiSelectDropdown)).isDisplayed());
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(standardMultiSelect)).isDisplayed());
    }

    // Selects an option from the Grouped Select dropdown
    public void selectGroupedValue(String optionText) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(selectValueDropdown));
        dropdown.click();
        By optionLocator = By.xpath("//div[@id='withOptGroup']//div[@role='option' and text()='" + optionText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(optionLocator)).click();
        assertTrue(dropdown.getText().contains(optionText));
    }

    // Selects an option from the Single dropdown
    public void selectTitleValue(String optionText) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(selectOneDropdown));
        dropdown.click();
        By optionLocator = By.xpath("//div[@id='selectOne']//div[@role='option' and text()='" + optionText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(optionLocator)).click();
        assertTrue(dropdown.getText().contains(optionText));
    }

    // Selects an option from the Old Style Select Menu
    public void selectOldStyleColor(String label, String expectedValue) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(oldStyleSelect)));
        select.selectByVisibleText(label);
        assertEquals(expectedValue, select.getFirstSelectedOption().getDomAttribute("value"));
    }

    // Selects multiple color tags from the React MultiSelect dropdown
    public void selectMultiColors(List<String> colors) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(multiSelectDropdown));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdown);
        dropdown.click();

        for (String color : colors) {
            By colorOption = By.xpath(
                    "//p[contains(., 'Multiselect drop down')]/following-sibling::div[1]//div[@role='option' and text()='"
                            + color + "']");
            wait.until(ExpectedConditions.elementToBeClickable(colorOption)).click();
        }

        //Click escape key to close the open menyu cleanly
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();

        for (String color : colors) {
            assertTrue(dropdown.getText().contains(color));
        }
    }

    // Selects multiple options from the Standard multi select
    public void selectStandardMultiCars(List<String> carValues) {
        WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(standardMultiSelect));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", selectElement);

        Select multiSelect = new Select(selectElement);
        for (String value : carValues) {
            multiSelect.selectByValue(value);
        }

        List<String> selectedValues = multiSelect.getAllSelectedOptions()
                .stream()
                .map(opt -> opt.getDomAttribute("value"))
                .toList();
        assertEquals(carValues, selectedValues);
    }
}
