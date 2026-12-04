package tests;

import data.StudentData.StudentProfile;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CommonActions;
import pages.PracticeFormPage;


public class PracticeFormTest {
    private WebDriver driver;
    private CommonActions common;
    private PracticeFormPage formPage;
    private static final String AVATAR_FILE_NAME = "student-avatar.png";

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
        formPage = new PracticeFormPage(driver);

        driver.get("https://demoqa.com/automation-practice-form");
        common.verifyUrl("https://demoqa.com/automation-practice-form");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Verifies Registration page on load
    // heading, form subheading, and all input controls on load
    @Test
    public void verifyPracticeFormOnLoadHeadingsAndControls() {
        common.verifyPageHeading("Practice Form");
        common.verifyFormTitle("Student Registration Form");
        formPage.verifyInitialPageState();
    }

    // Runs one isolated test execution per student profile defined in StudentData
    @ParameterizedTest(name = "Submit registration form for {0}")
    @MethodSource("data.StudentData#studentProfiles")
    public void fillAndSubmitStudentFormWithMultipleDataSets(StudentProfile student) {
        formPage.fillAndSubmitForm(student, AVATAR_FILE_NAME);
        formPage.verifySubmission(student, AVATAR_FILE_NAME);
    }
}
