package tests;

// Instead of hardcoding baseline and updated employee values inside the test class,
// we externalized them into WebTablesData for cleaner maintainability.
import data.WebTablesData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CommonActions;
import pages.WebTablesPage;

public class WebTablesTest {
    private WebDriver driver;
    private CommonActions common;
    private WebTablesPage webTables;

     @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions(); // Creates a configuration object where you customize chrome 
        options.setPageLoadStrategy(PageLoadStrategy.EAGER); //tells Selenium to proceed as soon as the DOM is ready
        // instead of waiting for slow third party ad banners
        
        // Runs headless by default when executing 'mvn test'; pass -Dheadless=false to watch the browser
        if (!"false".equalsIgnoreCase(System.getProperty("headless"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        common = new CommonActions(driver);
        webTables = new WebTablesPage(driver);

        driver.get("https://demoqa.com/webtables");
        common.verifyUrl("https://demoqa.com/webtables");
    }

    // Closes the browser session cleanly after each test
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    //Validates the initial state of the Web tables page on load
    @Test 
        public void verifyWebTablesOnLoadDefaultRecordsAndPagination() {
        common.verifyPageHeading("Web Tables");
        webTables.verifyInitialPageState(WebTablesData.DEFAULT_EMPLOYEES);
    }

    // Test to update the existing data from the record and verify that the data persist after saving
        @Test
    public void modifyExistingRecordsAndVerifyChangesAreSaved() {
        for (WebTablesData.EmployeeUpdate emp : WebTablesData.UPDATED_EMPLOYEES) {
            webTables.editRecord(
                    emp.currentName(),
                    emp.firstName(),
                    emp.lastName(),
                    emp.email(),
                    emp.age(),
                    emp.salary(),
                    emp.department()
            );

            webTables.verifyRecordInTable(
                    emp.firstName(),
                    emp.lastName(),
                    emp.email(),
                    emp.age(),
                    emp.salary(),
                    emp.department()
            );
        }
    }
}
