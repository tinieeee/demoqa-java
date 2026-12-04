package tests;

import data.SelectMenuData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CommonActions;
import pages.SelectMenuPage;


public class SelectMenuTest {
    private WebDriver driver;
    private CommonActions common;
    private SelectMenuPage selectMenuPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (!"false".equalsIgnoreCase(System.getProperty("headless"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        common = new CommonActions(driver);
        selectMenuPage = new SelectMenuPage(driver);

        driver.get("https://demoqa.com/select-menu");
        common.verifyUrl("https://demoqa.com/select-menu");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Verifies the page heading and all five dropdown controls render on load
    @Test
    public void verifySelectMenuOnLoadHeadingsAndDropdowns() {
        common.verifyPageHeading("Select Menu");
        selectMenuPage.verifyInitialPageState();
    }

    // Selects and verifies a value from each of the five dropdown implementations
    @Test
    public void selectValueFromEachTypeOfDropdown() {
        selectMenuPage.selectGroupedValue(SelectMenuData.GROUPED_OPTION);
        selectMenuPage.selectTitleValue(SelectMenuData.SELECT_ONE_OPTION);
        selectMenuPage.selectOldStyleColor(
                SelectMenuData.OLD_STYLE_COLOR_LABEL,
                SelectMenuData.OLD_STYLE_COLOR_VALUE
        );
        selectMenuPage.selectMultiColors(SelectMenuData.MULTI_SELECT_COLORS);
        selectMenuPage.selectStandardMultiCars(SelectMenuData.STANDARD_MULTI_CARS);
    }
}
